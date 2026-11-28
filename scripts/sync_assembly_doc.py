#!/usr/bin/env python3
"""
Sync the Bar Assembly Instructions Google Doc into docs/assembly.md and images/assembly/.

Usage:
    python3 scripts/sync_assembly_doc.py
    python3 scripts/sync_assembly_doc.py --zip /path/to/export.zip

Exports the Google Doc as an HTML+images zip, converts tables, lists, headings,
internal bookmarks, and links into clean GitHub-flavored Markdown, and saves
optimized assembly photos into images/assembly/ (kept separate from hardware/).
"""

import argparse
import html as html_lib
import io
import re
import shutil
import urllib.parse
import urllib.request
import zipfile
from html.parser import HTMLParser
from pathlib import Path

DOC_ID = "1mFv-3MVZ9bfA_YNBnJhy6OIoATGm-fL1KS-PPIM8Wjk"
DOC_URL = f"https://docs.google.com/document/d/{DOC_ID}/edit"
EXPORT_ZIP_URL = f"https://docs.google.com/document/d/{DOC_ID}/export?format=zip"

REPO_ROOT = Path(__file__).resolve().parent.parent
OUTPUT_MD = REPO_ROOT / "docs" / "assembly.md"
OUTPUT_IMG_DIR = REPO_ROOT / "images" / "assembly"


def unwrap_google_url(href: str) -> str:
    """Strip Google's redirect wrapper (https://www.google.com/url?q=...) if present."""
    if not href:
        return ""
    parsed = urllib.parse.urlparse(href)
    if parsed.netloc in ("www.google.com", "google.com") and parsed.path == "/url":
        qs = urllib.parse.parse_qs(parsed.query)
        if "q" in qs and qs["q"]:
            return qs["q"][0]
    return href


def github_slug(text: str) -> str:
    """Compute a GitHub-compatible Markdown heading anchor slug."""
    s = text.strip().lower()
    s = re.sub(r"[^\w\s-]", "", s)
    s = re.sub(r"\s", "-", s)
    return s


def parse_bold_italic_classes(html_text: str) -> tuple[set[str], set[str]]:
    """Extract CSS class names that set font-weight:700 or font-style:italic."""
    bold_classes: set[str] = set()
    italic_classes: set[str] = set()
    style_match = re.search(r"<style[^>]*>(.*?)</style>", html_text, re.DOTALL | re.IGNORECASE)
    if not style_match:
        return bold_classes, italic_classes
    css = style_match.group(1)
    for cls, body in re.findall(r"\.([a-zA-Z0-9_-]+)\s*\{([^}]*)\}", css):
        if re.search(r"font-weight\s*:\s*(?:700|bold)\b", body):
            bold_classes.add(cls)
        if re.search(r"font-style\s*:\s*italic\b", body):
            italic_classes.add(cls)
    return bold_classes, italic_classes


class GDocHTMLParser(HTMLParser):
    """Parse Google Docs exported HTML into structured blocks."""

    def __init__(self, bold_classes: set[str], italic_classes: set[str]):
        super().__init__(convert_charrefs=True)
        self.bold_classes = bold_classes
        self.italic_classes = italic_classes
        self.in_body = False
        self.in_comments_footer = False
        self.blocks: list[dict] = []
        self.bookmarks: dict[str, str] = {}
        self.pending_bookmark_ids: list[str] = []

        # Current block state
        self.current_block: dict | None = None
        self.list_stack: list[tuple[str, int]] = []  # (tag 'ul'|'ol', depth)
        self.in_table = False
        self.current_table: list[list[dict]] = []
        self.current_row: list[dict] | None = None
        self.current_cell: dict | None = None

        # Inline state
        self.span_stack: list[tuple[bool, bool]] = []
        self.link_href: str | None = None
        self.link_buf: list[str] = []
        self.inline_buf: list[str] = []

    def _is_bold(self) -> bool:
        return any(b for b, _ in self.span_stack)

    def _is_italic(self) -> bool:
        return any(i for _, i in self.span_stack)

    def _flush_inline_to_target(self, text: str) -> None:
        if self.link_href is not None:
            self.link_buf.append(text)
        else:
            self.inline_buf.append(text)

    def handle_starttag(self, tag: str, attrs: list[tuple[str, str | None]]) -> None:
        attr = dict(attrs)
        if tag == "body":
            self.in_body = True
            return
        if not self.in_body or self.in_comments_footer:
            return

        cls_list = (attr.get("class") or "").split()

        if tag in ("h1", "h2", "h3", "h4", "h5", "h6", "p"):
            if self.in_table and self.current_cell is not None:
                # Paragraph inside a table cell
                if self.inline_buf and not self.inline_buf[-1].endswith(" "):
                    self.inline_buf.append(" ")
                return
            level = 0
            if tag.startswith("h"):
                level = int(tag[1])
            elif "title" in cls_list:
                level = 2
            elif "subtitle" in cls_list:
                level = 3
            self.current_block = {
                "type": "heading" if level else "paragraph",
                "level": level,
                "id": attr.get("id"),
                "text": "",
            }
            self.inline_buf = []
        elif tag in ("ul", "ol"):
            self.list_stack.append((tag, len(self.list_stack)))
        elif tag == "li":
            list_type, depth = self.list_stack[-1] if self.list_stack else ("ul", 0)
            self.current_block = {
                "type": "list_item",
                "list_type": list_type,
                "depth": depth,
                "text": "",
            }
            self.inline_buf = []
        elif tag == "table":
            self.in_table = True
            self.current_table = []
        elif tag == "tr" and self.in_table:
            self.current_row = []
        elif tag in ("td", "th") and self.in_table and self.current_row is not None:
            colspan = int(attr.get("colspan") or 1)
            self.current_cell = {"colspan": colspan, "text": ""}
            self.inline_buf = []
        elif tag == "div":
            # Skip Google Docs comment blocks at the bottom of the exported HTML
            pass
        elif tag == "a":
            anchor_id = attr.get("id")
            if anchor_id and not anchor_id.startswith("cmnt_ref"):
                self.pending_bookmark_ids.append(anchor_id)
            href = attr.get("href")
            if href:
                if href.startswith("#cmnt_ref"):
                    self.in_comments_footer = True
                    return
                if href.startswith("#cmnt"):
                    # Skip Google Doc inline comment anchor markers like [a], [b]
                    self.link_href = "__SKIP_COMMENT__"
                    self.link_buf = []
                else:
                    self.link_href = unwrap_google_url(href)
                    self.link_buf = []
        elif tag == "span":
            bold = any(c in self.bold_classes for c in cls_list)
            italic = any(c in self.italic_classes for c in cls_list)
            self.span_stack.append((bold, italic))
        elif tag in ("b", "strong"):
            self.span_stack.append((True, False))
        elif tag in ("i", "em"):
            self.span_stack.append((False, True))
        elif tag == "br":
            self._flush_inline_to_target("  \n")
        elif tag == "img":
            src = attr.get("src") or ""
            title = (attr.get("title") or "").strip().lower()
            alt = (attr.get("alt") or "").strip()
            if title == "horizontal line":
                if not self.in_table:
                    self._flush_inline_to_target("\n---\n")
            elif src:
                token = f"[[IMG:{src}|{alt}]]"
                self._flush_inline_to_target(token)

    def handle_endtag(self, tag: str) -> None:
        if not self.in_body or self.in_comments_footer:
            return
        if tag == "body":
            self.in_body = False
            return

        if tag in ("h1", "h2", "h3", "h4", "h5", "h6", "p"):
            if self.in_table and self.current_cell is not None:
                return
            if self.current_block is not None:
                text = "".join(self.inline_buf).strip()
                self.current_block["text"] = text
                if self.current_block["type"] == "heading" and text:
                    clean_heading = re.sub(r"\[\[IMG:[^\]]+\]\]", "", text).strip()
                    clean_heading = re.sub(r"[*_`]", "", clean_heading).strip()
                    if clean_heading:
                        slug = github_slug(clean_heading)
                        if self.current_block.get("id"):
                            self.bookmarks[self.current_block["id"]] = slug
                        for bid in self.pending_bookmark_ids:
                            self.bookmarks[bid] = slug
                        self.pending_bookmark_ids.clear()
                if text:
                    self.blocks.append(self.current_block)
                self.current_block = None
                self.inline_buf = []
        elif tag in ("ul", "ol"):
            if self.list_stack:
                self.list_stack.pop()
        elif tag == "li":
            if self.current_block is not None:
                self.current_block["text"] = "".join(self.inline_buf).strip()
                if self.current_block["text"]:
                    self.blocks.append(self.current_block)
                self.current_block = None
                self.inline_buf = []
        elif tag in ("td", "th") and self.in_table and self.current_cell is not None:
            self.current_cell["text"] = re.sub(r"\s+", " ", "".join(self.inline_buf)).strip()
            if self.current_row is not None:
                self.current_row.append(self.current_cell)
            self.current_cell = None
            self.inline_buf = []
        elif tag == "tr" and self.in_table and self.current_row is not None:
            if any(c["text"] for c in self.current_row):
                self.current_table.append(self.current_row)
            self.current_row = None
        elif tag == "table" and self.in_table:
            if self.current_table:
                self.blocks.append({"type": "table", "rows": self.current_table})
            self.in_table = False
            self.current_table = []
        elif tag == "a":
            if self.link_href is not None:
                if self.link_href != "__SKIP_COMMENT__":
                    link_text = "".join(self.link_buf).strip()
                    if link_text:
                        self.inline_buf.append(f"[{link_text}]({self.link_href})")
                self.link_href = None
                self.link_buf = []
        elif tag in ("span", "b", "strong", "i", "em"):
            if self.span_stack:
                self.span_stack.pop()

    def handle_data(self, data: str) -> None:
        if not self.in_body or self.in_comments_footer:
            return
        if not data:
            return
        # Collapse newlines inside HTML source
        text = data.replace("\r", "").replace("\n", "")
        if not text:
            return
        if self.current_block and self.current_block["type"] == "heading":
            # Headings don't need extra **bold** wrapping
            self._flush_inline_to_target(text)
            return
        if self.link_href is not None:
            self._flush_inline_to_target(text)
            return

        stripped = text.strip()
        if stripped and self._is_bold() and not self.in_table:
            lead = text[: len(text) - len(text.lstrip())]
            trail = text[len(text.rstrip()) :]
            self._flush_inline_to_target(f"{lead}**{stripped}**{trail}")
        elif stripped and self._is_italic() and not self.in_table:
            lead = text[: len(text) - len(text.lstrip())]
            trail = text[len(text.rstrip()) :]
            self._flush_inline_to_target(f"{lead}*{stripped}*{trail}")
        else:
            self._flush_inline_to_target(text)


def save_optimized_image(raw_bytes: bytes, dest_stem: Path) -> Path:
    """Save extracted image, converting large PNG photos to compressed JPEG."""
    try:
        from PIL import Image

        im = Image.open(io.BytesIO(raw_bytes))
        max_dim = 1600
        if max(im.size) > max_dim:
            im.thumbnail((max_dim, max_dim), Image.Resampling.LANCZOS)
        # Convert opaque RGBA/RGB camera photos > 150 KB to JPEG
        if len(raw_bytes) > 150_000:
            if im.mode in ("RGBA", "LA", "P"):
                bg = Image.new("RGB", im.size, (255, 255, 255))
                if im.mode == "P":
                    im = im.convert("RGBA")
                bg.paste(im, mask=im.split()[-1] if "A" in im.mode else None)
                im = bg
            elif im.mode != "RGB":
                im = im.convert("RGB")
            out_path = dest_stem.with_suffix(".jpg")
            im.save(out_path, format="JPEG", quality=85, optimize=True)
            return out_path
        out_path = dest_stem.with_suffix(".png")
        im.save(out_path, format="PNG", optimize=True)
        return out_path
    except Exception:
        out_path = dest_stem.with_suffix(".png")
        out_path.write_bytes(raw_bytes)
        return out_path


def render_table(rows: list[list[dict]]) -> list[str]:
    """Render a Google Doc BOM/spec table cleanly into Markdown."""
    out: list[str] = []
    current_headers: list[str] | None = None
    table_rows: list[list[str]] = []

    def flush_subtable() -> None:
        nonlocal current_headers, table_rows
        if not table_rows:
            return
        if current_headers:
            cols = len(current_headers)
            out.append("| " + " | ".join(current_headers) + " |")
            out.append("| " + " | ".join(["---"] * cols) + " |")
        for r in table_rows:
            out.append("| " + " | ".join(c.replace("|", "\\|") for c in r) + " |")
        out.append("")
        table_rows = []

    for row in rows:
        if len(row) == 1 or (row[0]["colspan"] > 1 and all(not c["text"] for c in row[1:])):
            flush_subtable()
            current_headers = None
            section_title = row[0]["text"].strip("* ")
            if section_title:
                out.append(f"#### {section_title}\n")
            continue

        cells = [c["text"] for c in row]
        if current_headers is None and len(cells) >= 2:
            # First multi-column row is the header row
            current_headers = [c.strip("* ") or " " for c in cells]
            continue

        # Normalize row length to header length
        if current_headers is not None:
            while len(cells) < len(current_headers):
                cells.append("")
            cells = cells[: len(current_headers)]
        table_rows.append(cells)

    flush_subtable()
    return out


def convert_zip_to_markdown(zip_bytes: bytes) -> None:
    """Extract images, convert HTML to Markdown, and write docs/assembly.md."""
    with zipfile.ZipFile(io.BytesIO(zip_bytes)) as z:
        html_files = [n for n in z.namelist() if n.endswith(".html")]
        if not html_files:
            raise RuntimeError("No HTML file found inside exported Google Doc zip.")
        html_text = z.read(html_files[0]).decode("utf-8")

        bold_cls, italic_cls = parse_bold_italic_classes(html_text)
        parser = GDocHTMLParser(bold_cls, italic_cls)
        parser.feed(html_text)

        # Prepare clean images/assembly directory
        OUTPUT_IMG_DIR.mkdir(parents=True, exist_ok=True)
        for old_file in OUTPUT_IMG_DIR.iterdir():
            if old_file.is_file() and old_file.name != ".gitkeep":
                old_file.unlink()

        img_map: dict[str, str] = {}
        img_counter = 0

        def resolve_images(text: str) -> str:
            nonlocal img_counter

            def repl(m: re.Match) -> str:
                nonlocal img_counter
                src, alt = m.group(1), m.group(2)
                if src not in img_map:
                    try:
                        raw = z.read(src)
                    except KeyError:
                        return ""
                    img_counter += 1
                    saved = save_optimized_image(raw, OUTPUT_IMG_DIR / f"step_{img_counter:02d}")
                    rel = f"../images/assembly/{saved.name}"
                    img_map[src] = rel
                label = alt or f"Assembly step {img_counter}"
                return f"\n\n![{label}]({img_map[src]})\n\n"

            return re.sub(r"\[\[IMG:([^|\]]+)\|([^\]]*)\]\]", repl, text)

        def resolve_bookmarks(text: str) -> str:
            def repl(m: re.Match) -> str:
                bid = m.group(1)
                slug = parser.bookmarks.get(bid, bid)
                return f"(#{slug})"

            return re.sub(r"\(#(id\.[a-zA-Z0-9_-]+)\)", repl, text)

        md_lines: list[str] = [
            "# ThePerfectKiteBar — Complete Bar Assembly Instructions (22mm OD / 1.4mm Front Lines)",
            "",
            f"> **Source Document:** Synced from the [TPKB Assembly Instructions Google Doc]({DOC_URL}) using `scripts/sync_assembly_doc.py`.",
            "> For dynamic rope cutting & splicing calculations, see the [Rope Splicing & Cutting Dimensions Guide](rope_dimensions.md) and the [Interactive Splicing & Sizing Calculator](https://aniva.github.io/theperfectkitebar/docs/rope_calculator.html).",
            "",
            "---",
            "",
        ]

        ol_counters: dict[int, int] = {}
        for blk in parser.blocks:
            btype = blk["type"]
            if btype == "heading":
                ol_counters.clear()
                lvl = max(1, min(6, blk["level"]))
                text = resolve_bookmarks(resolve_images(blk["text"])).strip()
                # Clean redundant bold markers inside headings
                text = re.sub(r"\*\*(.*?)\*\*", r"\1", text).strip()
                if text:
                    if text.startswith("!["):
                        md_lines.append(text)
                    else:
                        md_lines.append(f"{'#' * lvl} {text}")
                    md_lines.append("")
            elif btype == "paragraph":
                # Stop before Google Docs comment footer blocks
                if blk.get("id") is None and re.match(r"^\[\[[a-z]+\]\]\(#cmnt_ref", blk["text"].strip()):
                    break
                ol_counters.clear()
                text = resolve_bookmarks(resolve_images(blk["text"])).strip()
                # Merge adjacent bold markers like **a****b** -> **ab**
                text = text.replace("****", "")
                if text and text != "---":
                    md_lines.append(text)
                    md_lines.append("")
            elif btype == "list_item":
                depth = blk["depth"]
                indent = "   " * depth
                text = resolve_bookmarks(resolve_images(blk["text"])).strip()
                text = text.replace("****", "")
                if blk["list_type"] == "ol":
                    ol_counters[depth] = ol_counters.get(depth, 0) + 1
                    md_lines.append(f"{indent}{ol_counters[depth]}. {text}")
                    if "![" in text:
                        md_lines.append("")
                else:
                    md_lines.append(f"{indent}- {text}")
            elif btype == "table":
                ol_counters.clear()
                rendered = render_table(blk["rows"])
                for line in rendered:
                    md_lines.append(resolve_bookmarks(line))

        content = "\n".join(md_lines)
        # Defense-in-depth: strip any personal emails or comment footers
        content = re.sub(r"\n\[\[[a-z]+\]\]\(#cmnt_ref\d+\).*", "", content, flags=re.DOTALL)
        content = re.sub(r"@?[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}", "[redacted]", content)
        content = re.sub(r"\n{3,}", "\n\n", content).strip() + "\n"
        OUTPUT_MD.write_text(content, encoding="utf-8")
        print(f"Synced {OUTPUT_MD.relative_to(REPO_ROOT)} ({img_counter} images saved to {OUTPUT_IMG_DIR.relative_to(REPO_ROOT)}/)")


def main() -> None:
    parser = argparse.ArgumentParser(description="Sync assembly instructions from Google Docs.")
    parser.add_argument("--zip", type=Path, help="Optional local Google Doc zip export to convert.")
    args = parser.parse_args()

    if args.zip:
        zip_bytes = args.zip.read_bytes()
    else:
        print(f"Downloading Google Doc export from {EXPORT_ZIP_URL}...")
        req = urllib.request.Request(EXPORT_ZIP_URL, headers={"User-Agent": "Mozilla/5.0"})
        with urllib.request.urlopen(req, timeout=60) as resp:
            zip_bytes = resp.read()

    convert_zip_to_markdown(zip_bytes)


if __name__ == "__main__":
    main()
