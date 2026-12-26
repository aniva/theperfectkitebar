// Loads site.config.json + catalog.json and applies include/exclude filters
function matchesFilter(id, rule) {
  if (!rule) return true;
  if (Array.isArray(rule.include) && rule.include.length > 0 && !rule.include.includes(id)) return false;
  if (Array.isArray(rule.exclude) && rule.exclude.includes(id)) return false;
  return true;
}

export async function loadSiteData() {
  const [cfgRes, catRes] = await Promise.all([
    fetch('./site.config.json', { cache: 'no-store' }),
    fetch('./catalog.json', { cache: 'no-store' })
  ]);
  const config = await cfgRes.json();
  const rawCatalog = await catRes.json();

  const subsystems = (rawCatalog.subsystems || [])
    .filter(s => matchesFilter(s.id, config.subsystems))
    .map(s => {
      const components = (s.components || [])
        .filter(c => matchesFilter(c.id, config.components))
        .map(c => ({
          ...c,
          variants: (c.variants || []).filter(v => matchesFilter(v.id, config.variants))
        }))
        .filter(c => c.variants.length > 0);
      return { ...s, components };
    })
    .filter(s => s.components.length > 0);

  const docs = (rawCatalog.docs || []).filter(d => matchesFilter(d.id, config.docs));

  return {
    config,
    catalog: { ...rawCatalog, subsystems, docs }
  };
}
