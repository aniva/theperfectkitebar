#!/usr/bin/env python3
"""
Sync the TPKB Bill of Materials (BOM) Google Sheet into docs/bom.md.

Usage:
    python3 scripts/sync_bom_sheet.py
    python3 scripts/sync_bom_sheet.py --xlsx /path/to/export.xlsx

Exports the shared Google Sheet as .xlsx, parses the relevant BOM tabs
(BOM Ropes and Bar, BOM QR and Swivel, BOM Tools, BOM parts shipping),
and generates clean GitHub-flavored Markdown at docs/bom.md (UTF-8, no BOM).
"""

import argparse
import io
import os
import urllib.request
import xml.etree.ElementTree as ET
import zipfile
from pathlib import Path

SHEET_ID = "15svGl55uW-zn0Cu85LUUS8AEBrIOmSCQ9AK3Igcy-KY"
SHEET_URL = f"https://docs.google.com/spreadsheets/d/{SHEET_ID}/edit?usp=drivesdk"
EXPORT_XLSX_URL = f"https://docs.google.com/spreadsheets/d/{SHEET_ID}/export?format=xlsx"

REPO_ROOT = Path(__file__).resolve().parent.parent
OUTPUT_MD = REPO_ROOT / "docs" / "bom.md"

NS = {
    "s": "http://schemas.openxmlformats.org/spreadsheetml/2006/main",
    "r": "http://schemas.openxmlformats.org/officeDocument/2006/relationships",
}


def download_xlsx(url: str) -> bytes:
    """Download the Google Sheet as an .xlsx archive."""
    req = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
    with urllib.request.urlopen(req, timeout=30) as resp:
        return resp.read()


def parse_xlsx_sheets(data: bytes) -> dict[str, list[dict[str, tuple[str, str]]]]:
    """
    Parse all sheets from .xlsx bytes.
    Returns {sheet_name: [ {col_letter: (text_value, hyperlink_url)}, ... ]}.
    """
    result: dict[str, list[dict[str, tuple[str, str]]]] = {}
    with zipfile.ZipFile(io.BytesIO(data)) as z:
        ss: list[str] = []
        if "xl/sharedStrings.xml" in z.namelist():
            root = ET.fromstring(z.read("xl/sharedStrings.xml"))
            for si in root.findall("s:si", NS):
                ss.append("".join(t.text or "" for t in si.iter(f"{{{NS['s']}}}t")))

        wb = ET.fromstring(z.read("xl/workbook.xml"))
        rels = ET.fromstring(z.read("xl/_rels/workbook.xml.rels"))
        rmap = {r.attrib["Id"]: r.attrib["Target"] for r in rels}

        for sh in wb.findall(".//s:sheet", NS):
            name = sh.attrib["name"]
            rid = sh.attrib[f"{{{NS['r']}}}id"]
            target = rmap[rid].lstrip("/")
            if not target.startswith("xl/"):
                target = "xl/" + target

            sdir, sfile = os.path.split(target)
            srel_path = f"{sdir}/_rels/{sfile}.rels"
            hrels: dict[str, str] = {}
            if srel_path in z.namelist():
                srel_root = ET.fromstring(z.read(srel_path))
                for r in srel_root:
                    hrels[r.attrib["Id"]] = r.attrib.get("Target", "")

            sroot = ET.fromstring(z.read(target))
            hlinks: dict[str, str] = {}
            for hl in sroot.findall(".//s:hyperlink", NS):
                ref = hl.attrib.get("ref", "")
                hrid = hl.attrib.get(f"{{{NS['r']}}}id", "")
                if ref and hrid in hrels:
                    hlinks[ref] = hrels[hrid]

            rows: list[dict[str, tuple[str, str]]] = []
            for row in sroot.findall(".//s:row", NS):
                row_dict: dict[str, tuple[str, str]] = {}
                for c in row.findall("s:c", NS):
                    ref = c.attrib.get("r", "")
                    col = "".join(ch for ch in ref if ch.isalpha())
                    t = c.attrib.get("t")
                    v = c.find("s:v", NS)
                    val = ""
                    if v is not None and v.text is not None:
                        val = ss[int(v.text)] if t == "s" else v.text
                    else:
                        is_el = c.find("s:is", NS)
                        if is_el is not None:
                            val = "".join(x.text or "" for x in is_el.iter(f"{{{NS['s']}}}t"))
                    val = " ".join(val.split())
                    link = hlinks.get(ref, "")
                    if val or link:
                        row_dict[col] = (val, link)
                if row_dict:
                    rows.append(row_dict)
            result[name] = rows
    return result


def fmt_price(val: str) -> str:
    """Format numeric CAD price string nicely."""
    if not val:
        return "—"
    try:
        num = float(val)
        return f"~${num:.2f}"
    except ValueError:
        return val


def fmt_qty(qty_val: str, unit_val: str) -> str:
    """Format quantity + unit cleanly."""
    if not qty_val:
        return "—"
    try:
        q = float(qty_val)
        q_str = str(int(q)) if q.is_integer() else f"{q:g}"
    except ValueError:
        q_str = qty_val
    return f"{q_str} {unit_val}".strip() if unit_val else q_str


def escape_md(text: str) -> str:
    """Escape pipe characters for Markdown tables."""
    return text.replace("|", "\\|")


def build_table(rows: list[dict[str, tuple[str, str]]]) -> list[str]:
    """Convert standard BOM sheet rows (cols C..K) into Markdown table lines."""
    lines = [
        "| Item | Params | Qty | Details | Unit Price (CAD) | Links |",
        "| :--- | :--- | :--- | :--- | :--- | :--- |",
    ]
    for r in rows[1:]:
        item = r.get("C", ("", ""))[0]
        if not item or item.lower().startswith("total"):
            continue
        params = r.get("D", ("—", ""))[0] or "—"
        qty = fmt_qty(r.get("E", ("", ""))[0], r.get("F", ("", ""))[0])
        details = r.get("G", ("—", ""))[0] or "—"
        article = r.get("H", ("", ""))[0]
        if article:
            details = f"{details} (`{article}`)"
        price = fmt_price(r.get("K", ("", ""))[0])

        links: list[str] = []
        oem_link = r.get("I", ("", ""))[1]
        shop_link = r.get("J", ("", ""))[1]
        if shop_link:
            links.append(f"[Shop]({shop_link})")
        if oem_link:
            links.append(f"[OEM]({oem_link})")
        links_str = " · ".join(links) if links else "—"

        lines.append(
            f"| {escape_md(item)} | {escape_md(params)} | {escape_md(qty)} | "
            f"{escape_md(details)} | {price} | {links_str} |"
        )
    return lines


def generate_markdown(sheets: dict[str, list[dict[str, tuple[str, str]]]]) -> str:
    """Generate the full docs/bom.md Markdown content."""
    parts: list[str] = [
        "# Bill of Materials (BOM) & Indicative Pricing",
        "",
        "> **Indicative Pricing Disclaimer:** All prices below are **indicative estimates in CAD** "
        "synced from the project's supplier tracking spreadsheet (JLC3DP, SendCutSend, Fogh Marine, "
        "AliExpress, Amazon, and McMaster-Carr). Supplier prices, shipping, exchange rates, and "
        "availability change frequently—always verify current quotes before ordering.",
        ">",
        f"> **Source Spreadsheet:** Synced from [custom bar BOM (for sharing)]({SHEET_URL}) "
        "using `scripts/sync_bom_sheet.py`.",
        ">",
        "> **Material Note:** Per [Errata & Field Incidents](errata.md), order structural nylon "
        "parts such as the **Cleat Base** and **V-Splitter** in **MJF (`PA12-HP` / `PA11-HP`)** "
        "rather than SLS. See also the [3D Print Material Selection Guide](../README.md#general-3d-print-material-selection-guide) "
        "and the [Interactive Rope Calculator](https://aniva.github.io/theperfectkitebar/docs/rope_calculator.html).",
        "",
        "---",
        "",
    ]

    sections = [
        ("BOM Ropes and Bar", "## 1. Bar, Trim, Ropes & Flying Lines"),
        ("BOM QR and Swivel", "## 2. Quick Release (QR) & Swivel"),
        ("BOM Tools", "## 3. Assembly & Drilling Tools"),
        ("BOM parts shipping", "## 4. Indicative Shipping (3D Prints & Laser Cut)"),
    ]

    for sheet_name, heading in sections:
        rows = sheets.get(sheet_name, [])
        if not rows:
            continue
        parts.append(heading)
        parts.append("")
        parts.extend(build_table(rows))
        parts.append("")

    return "\n".join(parts).rstrip() + "\n"


def main() -> None:
    parser = argparse.ArgumentParser(description="Sync TPKB BOM Google Sheet into docs/bom.md")
    parser.add_argument("--xlsx", type=Path, help="Optional local .xlsx export path")
    args = parser.parse_args()

    if args.xlsx:
        data = args.xlsx.read_bytes()
    else:
        print(f"Downloading BOM sheet from {EXPORT_XLSX_URL} ...")
        data = download_xlsx(EXPORT_XLSX_URL)

    sheets = parse_xlsx_sheets(data)
    md = generate_markdown(sheets)
    OUTPUT_MD.write_text(md, encoding="utf-8")
    print(f"Updated {OUTPUT_MD} ({len(md)} bytes)")


if __name__ == "__main__":
    main()
