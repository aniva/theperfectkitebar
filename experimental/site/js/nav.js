// Clean 4-item responsive navigation (with mobile drawer) & minimal footer
export function initChrome(activePage, config = {}) {
  const tools = Object.assign({ builder: true, ropeCalculator: true, miniClPrototype: false }, config.tools || {});
  const repoBase = config.repoBase || '../../';
  const ghUrl = config.githubUrl || 'https://github.com/aniva/theperfectkitebar';

  const toolItems = [];
  if (tools.builder) {
    toolItems.push({
      href: '../builder/builder.html',
      title: '3D Bar Builder',
      sub: 'Configure bar & download JLC3DP print pack'
    });
  }
  if (tools.ropeCalculator) {
    toolItems.push({
      href: repoBase + 'docs/rope_calculator.html',
      title: 'Rope & Splicing Calculator',
      sub: 'Cut lengths, bury allowances & throw sizing'
    });
  }
  if (tools.miniClPrototype) {
    toolItems.push({
      href: repoBase + 'docs/seatbelt_cl_prototype.html',
      title: 'Seatbelt Mini-CL Prototype',
      sub: 'Interactive click-in quick release concept'
    });
  }

  const navHost = document.getElementById('site-nav');
  if (navHost) {
    navHost.className = 'site-nav';
    navHost.innerHTML = `
      <div class="nav-inner">
        <a class="brand" href="./index.html">
          <span>${config.siteName || 'TPKB'}</span>
          <span class="brand-sub">${config.siteSubtitle || 'The Perfect Kite Bar'}</span>
        </a>
        <nav class="nav-menu" aria-label="Primary">
          <a class="nav-link ${activePage === 'home' ? 'active' : ''}" href="./index.html">Overview</a>
          <a class="nav-link ${activePage === 'hardware' ? 'active' : ''}" href="./hardware.html">Parts</a>
          ${toolItems.length ? `
          <div class="nav-drop" id="nav-tools-drop">
            <button class="nav-drop-btn" type="button" aria-expanded="false">Tools ▾</button>
            <div class="nav-drop-panel">
              ${toolItems.map(t => `
                <a class="nav-drop-item" href="${t.href}">
                  <strong>${t.title}</strong>
                  <span>${t.sub}</span>
                </a>
              `).join('')}
            </div>
          </div>` : ''}
          <a class="nav-link ${activePage === 'docs' ? 'active' : ''}" href="./docs.html">Guides</a>
        </nav>
        <div class="nav-right">
          <a class="nav-gh" href="${ghUrl}" target="_blank" rel="noopener">GitHub ↗</a>
          <button class="nav-burger" id="nav-burger" type="button" aria-label="Menu" aria-expanded="false">Menu</button>
        </div>
      </div>
      <div class="mobile-drawer" id="mobile-drawer">
        <a class="mob-link ${activePage === 'home' ? 'active' : ''}" href="./index.html">Overview</a>
        <a class="mob-link ${activePage === 'hardware' ? 'active' : ''}" href="./hardware.html">Parts &amp; 3D Models</a>
        <a class="mob-link ${activePage === 'docs' ? 'active' : ''}" href="./docs.html">Guides</a>
        ${toolItems.length ? `<div class="mob-label">Tools</div>` + toolItems.map(t =>
          `<a class="mob-link" href="${t.href}">${t.title}</a>`
        ).join('') : ''}
        <a class="mob-link" href="${ghUrl}" target="_blank" rel="noopener">GitHub ↗</a>
      </div>
    `;

    const drop = navHost.querySelector('#nav-tools-drop');
    if (drop) {
      const btn = drop.querySelector('.nav-drop-btn');
      btn.addEventListener('click', (e) => {
        e.stopPropagation();
        const open = drop.classList.toggle('open');
        btn.setAttribute('aria-expanded', String(open));
      });
      document.addEventListener('click', () => {
        drop.classList.remove('open');
        btn.setAttribute('aria-expanded', 'false');
      });
    }

    const burger = navHost.querySelector('#nav-burger');
    const drawer = navHost.querySelector('#mobile-drawer');
    burger.addEventListener('click', () => {
      const open = drawer.classList.toggle('open');
      burger.setAttribute('aria-expanded', String(open));
      burger.textContent = open ? 'Close' : 'Menu';
    });
  }

  const footerHost = document.getElementById('site-footer');
  if (footerHost) {
    footerHost.className = 'site-footer';
    footerHost.innerHTML = `
      <div class="container footer-inner">
        <div>
          <strong style="color:var(--ink);">The Perfect Kite Bar (TPKB)</strong>
          <p class="disclaimer">
            Open-source DIY kiteboarding hardware. Provided as-is for educational and personal fabrication use.
            Always proof-test your bar, lines, and quick release under load before riding.
          </p>
        </div>
        <div style="display:flex;gap:18px;flex-wrap:wrap;">
          <a href="./hardware.html">Parts</a>
          ${tools.builder ? '<a href="../builder/builder.html">3D Builder</a>' : ''}
          <a href="./docs.html#assembly">Assembly</a>
          <a href="./docs.html#bom">BOM</a>
          <a href="${ghUrl}" target="_blank" rel="noopener">GitHub</a>
        </div>
      </div>
    `;
  }
}
