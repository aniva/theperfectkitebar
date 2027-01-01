// Dedicated CAD Inspector & AI Edit-Prompt Picker (Three.js + occt-import-js)
// Keeps meshes in exact raw CAD world coordinates (mm) so every picked Edge midpoint,
// Face point/normal, and 2-point Measurement maps 1:1 to SolidCraft MCP.
import * as THREE from 'https://esm.sh/three@0.168.0';
import { OrbitControls } from 'https://esm.sh/three@0.168.0/examples/jsm/controls/OrbitControls.js';
import { RoomEnvironment } from 'https://esm.sh/three@0.168.0/examples/jsm/environments/RoomEnvironment.js';

const REPO_ROOT_REL = '../../';

function fmt(n, digits = 2) {
  const v = Math.abs(n) < 1e-6 ? 0 : n;
  return v.toFixed(digits);
}

function fmtPt(p, digits = 2) {
  return `[${fmt(p.x, digits)}, ${fmt(p.y, digits)}, ${fmt(p.z, digits)}]`;
}

// Group raw B-rep boundary segments by (faceA, faceB) and split into connected polyline chains
function extractBrepTopology(occtMesh, meshIdx) {
  const faces = occtMesh.brep_faces || [];
  const pos = occtMesh.attributes?.position?.array;
  const idx = occtMesh.index?.array;
  if (!pos || !idx) return { faceInfos: [], edgeInfos: [], triToFace: null, allEdgePos: null };

  const triCount = idx.length / 3;
  const triToFace = new Int32Array(triCount).fill(-1);
  const faceInfos = [];

  for (let f = 0; f < faces.length; f++) {
    const { first, last } = faces[f];
    let area = 0;
    const cx = { x: 0, y: 0, z: 0 };
    const nx = { x: 0, y: 0, z: 0 };
    const box = new THREE.Box3();
    const a = new THREE.Vector3(), b = new THREE.Vector3(), c = new THREE.Vector3();
    const ab = new THREE.Vector3(), ac = new THREE.Vector3(), cross = new THREE.Vector3();

    for (let t = first; t <= last && t < triCount; t++) {
      triToFace[t] = f;
      const i0 = idx[t * 3], i1 = idx[t * 3 + 1], i2 = idx[t * 3 + 2];
      a.set(pos[i0 * 3], pos[i0 * 3 + 1], pos[i0 * 3 + 2]);
      b.set(pos[i1 * 3], pos[i1 * 3 + 1], pos[i1 * 3 + 2]);
      c.set(pos[i2 * 3], pos[i2 * 3 + 1], pos[i2 * 3 + 2]);
      box.expandByPoint(a); box.expandByPoint(b); box.expandByPoint(c);
      ab.subVectors(b, a); ac.subVectors(c, a);
      cross.crossVectors(ab, ac);
      const triArea = 0.5 * cross.length();
      area += triArea;
      cx.x += ((a.x + b.x + c.x) / 3) * triArea;
      cx.y += ((a.y + b.y + c.y) / 3) * triArea;
      cx.z += ((a.z + b.z + c.z) / 3) * triArea;
      nx.x += cross.x * 0.5;
      nx.y += cross.y * 0.5;
      nx.z += cross.z * 0.5;
    }

    const centroid = area > 1e-9
      ? new THREE.Vector3(cx.x / area, cx.y / area, cx.z / area)
      : box.getCenter(new THREE.Vector3());
    const normal = new THREE.Vector3(nx.x, nx.y, nx.z);
    if (normal.lengthSq() > 1e-12) normal.normalize();

    faceInfos.push({
      uid: `M${meshIdx}:F${f}`,
      meshIdx,
      faceIdx: f,
      first,
      last,
      area,
      centroid,
      normal,
      bbox: box,
    });
  }

  // Build vertex-pair map to detect edges shared by two distinct B-rep faces
  // Quantize vertex positions to 1e-4 mm so duplicate vertices across faces stitch cleanly
  const vKeyOf = (vi) => {
    const x = Math.round(pos[vi * 3] * 10000);
    const y = Math.round(pos[vi * 3 + 1] * 10000);
    const z = Math.round(pos[vi * 3 + 2] * 10000);
    return `${x},${y},${z}`;
  };
  const vCoord = new Map();
  const edgeFaceMap = new Map(); // segKey -> { k1, k2, f1, f2 }

  for (let f = 0; f < faces.length; f++) {
    const { first, last } = faces[f];
    for (let t = first; t <= last && t < triCount; t++) {
      const i0 = idx[t * 3], i1 = idx[t * 3 + 1], i2 = idx[t * 3 + 2];
      const ks = [vKeyOf(i0), vKeyOf(i1), vKeyOf(i2)];
      const is = [i0, i1, i2];
      for (let q = 0; q < 3; q++) {
        if (!vCoord.has(ks[q])) {
          vCoord.set(ks[q], new THREE.Vector3(pos[is[q] * 3], pos[is[q] * 3 + 1], pos[is[q] * 3 + 2]));
        }
      }
      const pairs = [[0, 1], [1, 2], [2, 0]];
      for (const [p, q] of pairs) {
        const ka = ks[p], kb = ks[q];
        if (ka === kb) continue;
        const segKey = ka < kb ? `${ka}|${kb}` : `${kb}|${ka}`;
        const prev = edgeFaceMap.get(segKey);
        if (!prev) {
          edgeFaceMap.set(segKey, { k1: ka, k2: kb, f1: f, f2: -1 });
        } else if (prev.f1 !== f && prev.f2 === -1) {
          prev.f2 = f;
        }
      }
    }
  }

  // Group boundary segments by (fMin, fMax)
  const pairGroups = new Map();
  const allEdgeSegs = [];
  for (const seg of edgeFaceMap.values()) {
    if (seg.f2 === -1) continue;
    const fMin = Math.min(seg.f1, seg.f2);
    const fMax = Math.max(seg.f1, seg.f2);
    const p1 = vCoord.get(seg.k1);
    const p2 = vCoord.get(seg.k2);
    allEdgeSegs.push(p1.x, p1.y, p1.z, p2.x, p2.y, p2.z);
    const gKey = `${fMin}:${fMax}`;
    let arr = pairGroups.get(gKey);
    if (!arr) { arr = []; pairGroups.set(gKey, arr); }
    arr.push([seg.k1, seg.k2]);
  }

  // Split each (fMin, fMax) group into connected polyline chains
  const edgeInfos = [];
  let edgeCounter = 0;

  for (const [gKey, segs] of pairGroups.entries()) {
    const [fMin, fMax] = gKey.split(':').map(Number);
    const adj = new Map();
    for (let s = 0; s < segs.length; s++) {
      const [u, v] = segs[s];
      if (!adj.has(u)) adj.set(u, []);
      if (!adj.has(v)) adj.set(v, []);
      adj.get(u).push({ to: v, s });
      adj.get(v).push({ to: u, s });
    }
    const used = new Uint8Array(segs.length);

    const traceFrom = (startKey) => {
      const chain = [startKey];
      let cur = startKey;
      while (true) {
        const nbrs = adj.get(cur) || [];
        const next = nbrs.find(n => !used[n.s]);
        if (!next) break;
        used[next.s] = 1;
        cur = next.to;
        chain.push(cur);
      }
      return chain;
    };

    const chains = [];
    // Trace open chains starting from degree-1 (or odd-degree) vertices first
    for (const [k, nbrs] of adj.entries()) {
      if (nbrs.length !== 2) {
        while (nbrs.some(n => !used[n.s])) {
          const ch = traceFrom(k);
          if (ch.length >= 2) chains.push(ch);
        }
      }
    }
    // Trace remaining closed loops
    for (let s = 0; s < segs.length; s++) {
      if (!used[s]) {
        const ch = traceFrom(segs[s][0]);
        if (ch.length >= 2) chains.push(ch);
      }
    }

    for (const ch of chains) {
      const pts = ch.map(k => vCoord.get(k));
      let totalLen = 0;
      const cumLen = [0];
      const box = new THREE.Box3();
      for (let i = 0; i < pts.length; i++) {
        box.expandByPoint(pts[i]);
        if (i > 0) {
          totalLen += pts[i].distanceTo(pts[i - 1]);
          cumLen.push(totalLen);
        }
      }
      if (totalLen < 1e-4) continue;

      // Exact midpoint ON the curve (50% arc length)
      const half = totalLen * 0.5;
      let mid = pts[0].clone();
      for (let i = 1; i < pts.length; i++) {
        if (cumLen[i] >= half) {
          const segLen = cumLen[i] - cumLen[i - 1];
          const t = segLen > 1e-9 ? (half - cumLen[i - 1]) / segLen : 0;
          mid = new THREE.Vector3().lerpVectors(pts[i - 1], pts[i], t);
          break;
        }
      }

      const closed = ch[0] === ch[ch.length - 1];
      edgeInfos.push({
        uid: `M${meshIdx}:E${edgeCounter}`,
        meshIdx,
        edgeIdx: edgeCounter++,
        faceA: fMin,
        faceB: fMax,
        pts,
        length: totalLen,
        midpoint: mid,
        start: pts[0],
        end: pts[pts.length - 1],
        closed,
        bbox: box,
      });
    }
  }

  const allEdgePos = allEdgeSegs.length ? new Float32Array(allEdgeSegs) : null;
  return { faceInfos, edgeInfos, triToFace, allEdgePos };
}

export class CadInspector {
  constructor(canvasWrapEl, pinLayerEl, callbacks = {}) {
    this.wrapEl = canvasWrapEl;
    this.pinLayerEl = pinLayerEl;
    this.cb = callbacks;

    this.occtPromise = null;
    this.loadSeq = 0;
    this.currentPath = '';
    this.mode = 'edge'; // 'edge' | 'face' | 'measure' | 'body' | 'orbit'
    this.isOrtho = false;
    this.xray = false;
    this.showEdges = true;
    this.selectedBodyIdx = new Set();

    // Scene state
    this.partGroup = null;
    this.meshes = [];        // Three.Mesh[] (with .userData.topo)
    this.edgeLines = [];
    this.partBBox = new THREE.Box3();
    this.partCenter = new THREE.Vector3();
    this.partRadius = 60;

    // Clipping plane + Shapr3D-style Stencil Cap & Frame
    this.clipAxis = 'none'; // 'none' | 'x' | 'y' | 'z'
    this.clipFlip = false;
    this.clipValue = 0;
    this.clipPlane = new THREE.Plane(new THREE.Vector3(1, 0, 0), 1e9);
    this.stencilGroups = [];
    this.showSectionFrame = true;

    // Highlights & Selections
    this.hoverObj = null;
    this.hoverData = null;
    this.selections = []; // { id, type, uid, data, note, highlightObj, pinEl }
    this.nextSelId = 1;
    this.measureStart = null;
    this.measureTempMarker = null;

    // Renderer (stencil: true enables solid hatched CAD section caps)
    this.scene = new THREE.Scene();
    this.scene.background = new THREE.Color(0xf1f5f9);

    this.renderer = new THREE.WebGLRenderer({ antialias: true, stencil: true });
    this.renderer.setPixelRatio(Math.min(window.devicePixelRatio, 2));
    this.renderer.localClippingEnabled = true;
    this.renderer.toneMapping = THREE.ACESFilmicToneMapping;
    this.renderer.toneMappingExposure = 1.05;
    canvasWrapEl.appendChild(this.renderer.domElement);

    // Build Shapr3D-style hatched section cap plane + cyan guide frame
    this._initSectionCap();

    // Studio environment + lighting
    const pmrem = new THREE.PMREMGenerator(this.renderer);
    this.scene.environment = pmrem.fromScene(new RoomEnvironment(), 0.04).texture;
    const key = new THREE.DirectionalLight(0xffffff, 1.25);
    key.position.set(160, -220, 260);
    this.scene.add(key);
    const fill = new THREE.DirectionalLight(0xe2e8f0, 0.75);
    fill.position.set(-180, 160, 140);
    this.scene.add(fill);
    this.scene.add(new THREE.AmbientLight(0xffffff, 0.45));

    // Origin Triad Axes (always at true CAD 0,0,0)
    this.axesHelper = new THREE.AxesHelper(24);
    this.scene.add(this.axesHelper);

    // Highlight container
    this.overlayGroup = new THREE.Group();
    this.scene.add(this.overlayGroup);

    // Cameras
    const w = canvasWrapEl.clientWidth || 900;
    const h = canvasWrapEl.clientHeight || 600;
    this.perspCam = new THREE.PerspectiveCamera(35, w / h, 0.1, 5000);
    this.perspCam.up.set(0, 0, 1);
    this.perspCam.position.set(120, -140, 100);

    this.orthoCam = new THREE.OrthographicCamera(-80, 80, 60, -60, -2000, 5000);
    this.orthoCam.up.set(0, 0, 1);
    this.camera = this.perspCam;

    this.controls = new OrbitControls(this.camera, this.renderer.domElement);
    this.controls.enableDamping = true;
    this.controls.dampingFactor = 0.08;

    this.raycaster = new THREE.Raycaster();
    this.pointer = new THREE.Vector2();
    this.downPos = { x: 0, y: 0 };

    this._bindEvents();
    this.resize();
    window.addEventListener('resize', () => this.resize());
    this._animate();
  }

  _initSectionCap() {
    // Procedural crisp 45-degree high-contrast CAD diagonal hatch texture
    const c = document.createElement('canvas');
    c.width = 64; c.height = 64;
    const ctx = c.getContext('2d');
    ctx.fillStyle = '#2563eb'; // rich high-contrast CAD royal blue section cut fill
    ctx.fillRect(0, 0, 64, 64);
    ctx.strokeStyle = 'rgba(15, 23, 42, 0.55)';
    ctx.lineWidth = 4;
    ctx.beginPath();
    for (let i = -64; i <= 128; i += 16) {
      ctx.moveTo(i, 0);
      ctx.lineTo(i + 64, 64);
    }
    ctx.stroke();

    const tex = new THREE.CanvasTexture(c);
    tex.colorSpace = THREE.SRGBColorSpace;
    tex.wrapS = THREE.RepeatWrapping;
    tex.wrapT = THREE.RepeatWrapping;
    tex.repeat.set(36, 36);
    tex.anisotropy = 8;

    const capMat = new THREE.MeshBasicMaterial({
      color: 0xffffff,
      map: tex,
      toneMapped: false,
      side: THREE.DoubleSide,
      stencilWrite: true,
      stencilRef: 0,
      stencilFunc: THREE.NotEqualStencilFunc,
      stencilFail: THREE.ReplaceStencilOp,
      stencilZFail: THREE.ReplaceStencilOp,
      stencilZPass: THREE.ReplaceStencilOp,
    });
    this.sectionCapMesh = new THREE.Mesh(new THREE.PlaneGeometry(1, 1), capMat);
    this.sectionCapMesh.renderOrder = 2.1;
    this.sectionCapMesh.visible = false;
    this.scene.add(this.sectionCapMesh);

    // Subtle cyan cutting-plane outline frame (Shapr3D visual cue)
    const frameGeo = new THREE.EdgesGeometry(new THREE.PlaneGeometry(1, 1));
    this.sectionFrame = new THREE.LineSegments(
      frameGeo,
      new THREE.LineBasicMaterial({ color: 0x0284c7, transparent: true, opacity: 0.75 })
    );
    this.sectionFrame.visible = false;
    this.scene.add(this.sectionFrame);
  }

  _bindEvents() {
    const dom = this.renderer.domElement;
    dom.addEventListener('pointerdown', (e) => {
      this.downPos.x = e.clientX;
      this.downPos.y = e.clientY;
    });
    dom.addEventListener('pointermove', (e) => this._onPointerMove(e));
    dom.addEventListener('pointerup', (e) => {
      if (e.button !== 0) return;
      const dx = e.clientX - this.downPos.x;
      const dy = e.clientY - this.downPos.y;
      if (dx * dx + dy * dy > 25) return; // dragged to orbit
      this._onClick(e);
    });
  }

  resize() {
    const w = this.wrapEl.clientWidth || 900;
    const h = this.wrapEl.clientHeight || 600;
    const aspect = w / h;
    this.perspCam.aspect = aspect;
    this.perspCam.updateProjectionMatrix();

    const halfH = (this.orthoCam.top - this.orthoCam.bottom) / 2 || 60;
    this.orthoCam.left = -halfH * aspect;
    this.orthoCam.right = halfH * aspect;
    this.orthoCam.top = halfH;
    this.orthoCam.bottom = -halfH;
    this.orthoCam.updateProjectionMatrix();

    this.renderer.setSize(w, h);
  }

  _animate() {
    requestAnimationFrame(() => this._animate());
    this.controls.update();
    this.renderer.render(this.scene, this.camera);
    this._updatePinPositions();
  }

  _updatePinPositions() {
    if (!this.pinLayerEl) return;
    const w = this.wrapEl.clientWidth;
    const h = this.wrapEl.clientHeight;
    const v = new THREE.Vector3();
    for (const sel of this.selections) {
      if (!sel.pinEl || !sel.anchor) continue;
      v.copy(sel.anchor).project(this.camera);
      if (v.z < -1 || v.z > 1) {
        sel.pinEl.style.display = 'none';
        continue;
      }
      const x = (v.x * 0.5 + 0.5) * w;
      const y = (-v.y * 0.5 + 0.5) * h;
      sel.pinEl.style.display = 'flex';
      sel.pinEl.style.transform = `translate(${x.toFixed(1)}px, ${y.toFixed(1)}px) translate(-50%, -50%)`;
    }
  }

  async _ensureOcct() {
    if (!this.occtPromise) {
      this.occtPromise = new Promise((resolve, reject) => {
        if (window.occtimportjs) { window.occtimportjs().then(resolve, reject); return; }
        const s = document.createElement('script');
        s.src = 'https://cdn.jsdelivr.net/npm/occt-import-js@0.0.22/dist/occt-import-js.js';
        s.onload = () => window.occtimportjs().then(resolve, reject);
        s.onerror = () => reject(new Error('Failed to load occt-import-js'));
        document.head.appendChild(s);
      });
    }
    return this.occtPromise;
  }

  async loadStepFromPath(relPath, opts = {}) {
    const seq = ++this.loadSeq;
    this.cb.onStatus?.(`Loading ${relPath.split('/').pop()}…`, false);
    const sep = relPath.includes('?') ? '&' : '?';
    const resp = await fetch(`${REPO_ROOT_REL}${relPath}${sep}t=${Date.now()}`, { cache: 'no-store' });
    if (!resp.ok) throw new Error(`HTTP ${resp.status} for ${relPath}`);
    const bytes = new Uint8Array(await resp.arrayBuffer());
    if (seq !== this.loadSeq) return;
    await this._loadStepBytes(bytes, relPath, seq, opts);
  }

  async loadStepFromFile(file) {
    const seq = ++this.loadSeq;
    this.cb.onStatus?.(`Loading ${file.name}…`, false);
    const bytes = new Uint8Array(await file.arrayBuffer());
    if (seq !== this.loadSeq) return;
    await this._loadStepBytes(bytes, file.name, seq, {});
  }

  async _loadStepBytes(bytes, labelPath, seq, opts = {}) {
    const occt = await this._ensureOcct();
    if (seq !== this.loadSeq) return;

    this.cb.onStatus?.('Tessellating B-rep faces & edges…', false);
    const res = occt.ReadStepFile(bytes, null);
    if (seq !== this.loadSeq) return;
    if (!res.success || !res.meshes?.length) throw new Error('STEP parse returned 0 meshes');

    // Clear old part + selections
    this.clearSelections();
    this._clearHover();
    if (this.partGroup) {
      this.scene.remove(this.partGroup);
      this.partGroup.traverse(o => {
        o.geometry?.dispose?.();
        if (Array.isArray(o.material)) o.material.forEach(m => m.dispose());
        else o.material?.dispose?.();
      });
    }

    this.currentPath = labelPath;
    this.partGroup = new THREE.Group();
    this.meshes = [];
    this.edgeLines = [];
    this.stencilGroups = [];
    this.selectedBodyIdx = new Set();
    this.partBBox = new THREE.Box3();

    const clipPlanes = this._activeClipPlanes();
    let totalFaces = 0, totalEdges = 0;
    const MULTI_PALETTE = [
      0x94a3b8, // Slate (Core / Body)
      0x0ea5e9, // Sky Blue (Lever / Claw)
      0x10b981, // Emerald (Pull-Knob / Cap)
      0xf97316, // Safety Orange (Bungee / Cord)
      0xa855f7, // Purple
      0xeab308, // Amber
      0xec4899, // Pink
      0x14b8a6, // Teal
    ];
    const isMulti = res.meshes.length > 1;
    const isMetal = /ti|slm|316|metal|center|swivel-shaft|v-splitter/i.test(labelPath);
    const isStealth = /stealth/i.test(labelPath);

    // Precompute bounding boxes so multi-body Stealth assemblies always map exact colors
    // regardless of OCCT's internal mesh return order (even when STEP brep names are blank).
    const meshBoxes = res.meshes.map(m => {
      const box = new THREE.Box3();
      const arr = m.attributes?.position?.array;
      if (arr) {
        const v = new THREE.Vector3();
        for (let i = 0; i < arr.length; i += 3) box.expandByPoint(v.set(arr[i], arr[i + 1], arr[i + 2]));
      }
      return box;
    });

    res.meshes.forEach((m, meshIdx) => {
      const geo = new THREE.BufferGeometry();
      geo.setAttribute('position', new THREE.Float32BufferAttribute(m.attributes.position.array, 3));
      if (m.attributes.normal) {
        geo.setAttribute('normal', new THREE.Float32BufferAttribute(m.attributes.normal.array, 3));
      } else {
        geo.computeVertexNormals();
      }
      if (m.index) geo.setIndex(Array.from(m.index.array));

      const mName = (m.name || '').trim();
      const b = meshBoxes[meshIdx];
      const sz = b.getSize(new THREE.Vector3());
      const diag = sz.length();

      let role = '';
      if (/jaw.?bungee|jaw.?cord/i.test(mName)) role = 'jawcord';
      else if (/bungee|cord|elastic|rope|line/i.test(mName)) role = 'cord';
      else if (/knob|cap|button|tab/i.test(mName)) role = 'knob';
      else if (/lever|claw|jaw/i.test(mName)) role = 'lever';
      else if (/core|body|hub|shaft/i.test(mName)) role = 'core';
      else if (isMulti && isStealth) {
        if (b.min.x < -95) role = 'core';
        else if (b.min.x < -40) role = 'cord';
        else if (b.min.x < 0) role = 'jawcord';
        else if (diag < 25) role = 'knob';
        else role = 'lever';
      }

      const isCord = role === 'cord' || role === 'jawcord';
      let meshColor = isMetal ? 0xcbd5e1 : 0xd8dee9;
      if (isMulti) {
        if (role === 'jawcord') meshColor = 0xec4899;
        else if (role === 'cord') meshColor = 0xf97316;
        else if (role === 'knob') meshColor = 0x10b981;
        else if (role === 'lever') meshColor = 0x0ea5e9;
        else if (role === 'core') meshColor = 0x94a3b8;
        else if (Array.isArray(m.color) && m.color.length >= 3) {
          meshColor = new THREE.Color(m.color[0], m.color[1], m.color[2]).getHex();
        } else {
          meshColor = MULTI_PALETTE[meshIdx % MULTI_PALETTE.length];
        }
      }
      const keepOpaqueInXray = isCord;
      const mat = new THREE.MeshStandardMaterial({
        color: meshColor,
        metalness: isMetal && !isCord ? 0.55 : 0.08,
        roughness: isMetal && !isCord ? 0.32 : (isCord ? 0.45 : 0.52),
        side: THREE.FrontSide,
        clippingPlanes: clipPlanes,
        transparent: this.xray && !keepOpaqueInXray,
        opacity: (this.xray && !keepOpaqueInXray) ? 0.28 : 1.0,
        depthWrite: !(this.xray && !keepOpaqueInXray),
        polygonOffset: true,
        polygonOffsetFactor: 1,
        polygonOffsetUnits: 1,
      });

      const ROLE_LABELS = {
        core: 'Core (Body)',
        lever: 'Lever (Claw)',
        knob: 'Pull-Knob',
        cord: 'Bungee Cord',
        jawcord: 'Jaw Snap Bungee',
      };
      const displayLabel = ROLE_LABELS[role] || mName || `Body ${meshIdx + 1}`;
      const colorCss = '#' + new THREE.Color(meshColor).getHexString();

      const mesh = new THREE.Mesh(geo, mat);
      const topo = extractBrepTopology(m, meshIdx);
      mesh.userData = {
        meshIdx,
        name: mName || role || `Body ${meshIdx + 1}`,
        label: displayLabel,
        role,
        colorHex: meshColor,
        colorCss,
        keepOpaqueInXray,
        topo,
        occtMesh: m,
        edgeLine: null,
        stencilGroup: null,
      };
      totalFaces += topo.faceInfos.length;
      totalEdges += topo.edgeInfos.length;

      this.partGroup.add(mesh);
      this.meshes.push(mesh);

      // WebGL Stencil passes for solid hatched section cap
      const sGroup = new THREE.Group();
      const baseStencil = {
        depthWrite: false,
        depthTest: false,
        colorWrite: false,
        stencilWrite: true,
        stencilFunc: THREE.AlwaysStencilFunc,
        clippingPlanes: [this.clipPlane],
      };
      const backMesh = new THREE.Mesh(geo, new THREE.MeshBasicMaterial({
        ...baseStencil,
        side: THREE.BackSide,
        stencilFail: THREE.IncrementWrapStencilOp,
        stencilZFail: THREE.IncrementWrapStencilOp,
        stencilZPass: THREE.IncrementWrapStencilOp,
      }));
      backMesh.renderOrder = 1;
      const frontMesh = new THREE.Mesh(geo, new THREE.MeshBasicMaterial({
        ...baseStencil,
        side: THREE.FrontSide,
        stencilFail: THREE.DecrementWrapStencilOp,
        stencilZFail: THREE.DecrementWrapStencilOp,
        stencilZPass: THREE.DecrementWrapStencilOp,
      }));
      frontMesh.renderOrder = 1;
      sGroup.add(backMesh, frontMesh);
      sGroup.visible = false;
      this.partGroup.add(sGroup);
      this.stencilGroups.push(sGroup);
      mesh.userData.stencilGroup = sGroup;
      geo.computeBoundingBox();
      if (geo.boundingBox) this.partBBox.union(geo.boundingBox);

      if (topo.allEdgePos) {
        const eGeo = new THREE.BufferGeometry();
        eGeo.setAttribute('position', new THREE.Float32BufferAttribute(topo.allEdgePos, 3));
        const eMat = new THREE.LineBasicMaterial({
          color: 0x334155,
          transparent: true,
          opacity: 0.65,
          clippingPlanes: clipPlanes,
        });
        const lines = new THREE.LineSegments(eGeo, eMat);
        lines.visible = this.showEdges;
        this.partGroup.add(lines);
        this.edgeLines.push(lines);
        mesh.userData.edgeLine = lines;
      }
    });

    this.scene.add(this.partGroup);
    this.partBBox.getCenter(this.partCenter);
    const sz = this.partBBox.getSize(new THREE.Vector3());
    this.partRadius = Math.max(sz.length() * 0.5, 10);

    if (!opts.preserveCamera) {
      this.setClipAxis('none');
      this.setView('iso');
    } else {
      this._applyClipPlane();
    }
    this.cb.onStatus?.('', true);
    this.cb.onModelLoaded?.({
      path: labelPath,
      bbox: this.partBBox,
      size: sz,
      faceCount: totalFaces,
      edgeCount: totalEdges,
    });
    this.cb.onObjectsChange?.(this.getObjects());
  }

  getObjects() {
    return this.meshes.map((m, i) => ({
      index: i,
      label: m.userData.label,
      role: m.userData.role,
      colorCss: m.userData.colorCss,
      visible: m.visible,
      selected: this.selectedBodyIdx.has(i),
      faceCount: m.userData.topo?.faceInfos?.length || 0,
      edgeCount: m.userData.topo?.edgeInfos?.length || 0,
    }));
  }

  _syncMeshState(m) {
    const idx = m.userData.meshIdx;
    const vis = m.visible;
    const sel = this.selectedBodyIdx.has(idx);
    if (m.userData.edgeLine) {
      m.userData.edgeLine.visible = vis && this.showEdges;
      m.userData.edgeLine.material.color.setHex(sel ? 0x0284c7 : 0x334155);
      m.userData.edgeLine.material.opacity = sel ? 1.0 : 0.65;
    }
    if (m.userData.stencilGroup) {
      m.userData.stencilGroup.visible = vis && this.clipAxis !== 'none' && !this.xray;
    }
    m.material.emissive.setHex(sel ? 0x0369a1 : 0x000000);
    m.material.emissiveIntensity = sel ? 0.32 : 0.0;
    m.material.needsUpdate = true;
  }

  setObjectVisible(index, visible) {
    const m = this.meshes[index];
    if (!m) return;
    m.visible = !!visible;
    if (!m.visible) this.selectedBodyIdx.delete(index);
    this._syncMeshState(m);
    this._clearHover();
    this.cb.onObjectsChange?.(this.getObjects());
  }

  toggleObjectVisible(index) {
    const m = this.meshes[index];
    if (!m) return;
    this.setObjectVisible(index, !m.visible);
  }

  soloObject(index) {
    if (!this.meshes[index]) return;
    const othersVisible = this.meshes.some((m, i) => i !== index && m.visible);
    this.meshes.forEach((m, i) => {
      m.visible = othersVisible ? (i === index) : true;
      if (!m.visible) this.selectedBodyIdx.delete(i);
      this._syncMeshState(m);
    });
    this._clearHover();
    this.cb.onObjectsChange?.(this.getObjects());
  }

  showAllObjects() {
    this.meshes.forEach((m) => {
      m.visible = true;
      this._syncMeshState(m);
    });
    this.cb.onObjectsChange?.(this.getObjects());
  }

  selectObject(index, additive = false) {
    const m = this.meshes[index];
    if (!m) return;
    if (!additive) {
      const wasOnly = this.selectedBodyIdx.size === 1 && this.selectedBodyIdx.has(index);
      this.selectedBodyIdx.clear();
      if (!wasOnly) this.selectedBodyIdx.add(index);
    } else {
      if (this.selectedBodyIdx.has(index)) this.selectedBodyIdx.delete(index);
      else this.selectedBodyIdx.add(index);
    }
    this.meshes.forEach(mesh => this._syncMeshState(mesh));
    this.cb.onObjectsChange?.(this.getObjects());
  }

  clearObjectSelection() {
    if (!this.selectedBodyIdx.size) return;
    this.selectedBodyIdx.clear();
    this.meshes.forEach(mesh => this._syncMeshState(mesh));
    this.cb.onObjectsChange?.(this.getObjects());
  }

  hideSelectedObjects() {
    if (!this.selectedBodyIdx.size) return;
    for (const idx of [...this.selectedBodyIdx]) {
      const m = this.meshes[idx];
      if (m) {
        m.visible = false;
        this.selectedBodyIdx.delete(idx);
        this._syncMeshState(m);
      }
    }
    this._clearHover();
    this.cb.onObjectsChange?.(this.getObjects());
  }

  focusObject(index) {
    const m = this.meshes[index];
    if (!m) return;
    if (!m.visible) this.setObjectVisible(index, true);
    m.geometry.computeBoundingBox();
    const box = m.geometry.boundingBox;
    if (!box) return;
    const c = box.getCenter(new THREE.Vector3());
    const sz = box.getSize(new THREE.Vector3());
    const dir = this.camera.position.clone().sub(this.controls.target).normalize();
    const dist = Math.max(sz.length() * 1.35, 22);
    this.controls.target.copy(c);
    this.camera.position.copy(c).addScaledVector(dir, dist);
    this.controls.update();
  }

  setMode(mode) {
    this.mode = mode;
    this._clearHover();
    this._clearMeasureTemp();
  }

  setEdgesVisible(on) {
    this.showEdges = on;
    this.meshes.forEach(m => {
      if (m.userData.edgeLine) m.userData.edgeLine.visible = on && m.visible;
    });
  }

  setXray(on) {
    this.xray = on;
    this.meshes.forEach(m => {
      const trans = on && !m.userData?.keepOpaqueInXray;
      m.material.transparent = trans;
      m.material.opacity = trans ? 0.28 : 1.0;
      m.material.depthWrite = !trans;
      m.material.needsUpdate = true;
      if (m.userData.stencilGroup) m.userData.stencilGroup.visible = m.visible && this.clipAxis !== 'none' && !on;
    });
    const active = this.clipAxis !== 'none';
    if (this.sectionCapMesh) this.sectionCapMesh.visible = active && !on;
  }

  setOrtho(on) {
    if (this.isOrtho === on) return;
    this.isOrtho = on;
    const target = this.controls.target.clone();
    const offset = this.camera.position.clone().sub(target);
    const dist = offset.length();
    const aspect = (this.wrapEl.clientWidth || 900) / (this.wrapEl.clientHeight || 600);

    if (on) {
      const halfH = Math.tan(THREE.MathUtils.degToRad(this.perspCam.fov / 2)) * dist;
      this.orthoCam.left = -halfH * aspect;
      this.orthoCam.right = halfH * aspect;
      this.orthoCam.top = halfH;
      this.orthoCam.bottom = -halfH;
      this.orthoCam.zoom = 1;
      this.orthoCam.position.copy(this.perspCam.position);
      this.orthoCam.updateProjectionMatrix();
      this.camera = this.orthoCam;
    } else {
      const halfH = (this.orthoCam.top - this.orthoCam.bottom) / (2 * this.orthoCam.zoom);
      const newDist = halfH / Math.tan(THREE.MathUtils.degToRad(this.perspCam.fov / 2));
      this.perspCam.position.copy(target).add(offset.normalize().multiplyScalar(newDist));
      this.perspCam.updateProjectionMatrix();
      this.camera = this.perspCam;
    }
    this.controls.object = this.camera;
    this.controls.target.copy(target);
    this.controls.update();
  }

  setView(viewName) {
    const c = this.partCenter;
    const d = this.partRadius * 2.45;
    const dirs = {
      iso: new THREE.Vector3(0.75, -0.95, 0.65).normalize(),
      front: new THREE.Vector3(0, -1, 0),
      back: new THREE.Vector3(0, 1, 0),
      top: new THREE.Vector3(0, -0.001, 1).normalize(),
      bottom: new THREE.Vector3(0, 0.001, -1).normalize(),
      left: new THREE.Vector3(-1, 0, 0),
      right: new THREE.Vector3(1, 0, 0),
    };
    const dir = dirs[viewName] || dirs.iso;
    this.controls.target.copy(c);
    this.perspCam.position.copy(c).addScaledVector(dir, d);
    this.orthoCam.position.copy(c).addScaledVector(dir, d);
    const aspect = (this.wrapEl.clientWidth || 900) / (this.wrapEl.clientHeight || 600);
    const halfH = this.partRadius * 1.15;
    this.orthoCam.left = -halfH * aspect;
    this.orthoCam.right = halfH * aspect;
    this.orthoCam.top = halfH;
    this.orthoCam.bottom = -halfH;
    this.orthoCam.zoom = 1;
    this.orthoCam.updateProjectionMatrix();
    this.controls.update();
  }

  focusPoint(pt) {
    const dir = this.camera.position.clone().sub(this.controls.target).normalize();
    const dist = Math.max(this.partRadius * 0.65, 22);
    this.controls.target.copy(pt);
    this.camera.position.copy(pt).addScaledVector(dir, dist);
    this.controls.update();
  }

  _activeClipPlanes() {
    return this.clipAxis === 'none' ? [] : [this.clipPlane];
  }

  setClipAxis(axis) {
    this.clipAxis = axis;
    if (axis !== 'none' && !this.partBBox.isEmpty()) {
      this.clipValue = this.partCenter[axis];
    }
    this._applyClipPlane();
    return {
      axis,
      value: this.clipValue,
      min: axis === 'none' ? 0 : this.partBBox.min[axis] - 1,
      max: axis === 'none' ? 0 : this.partBBox.max[axis] + 1,
    };
  }

  setClipValue(val) {
    this.clipValue = val;
    this._applyClipPlane();
  }

  setClipFlip(flip) {
    this.clipFlip = flip;
    this._applyClipPlane();
  }

  _applyClipPlane() {
    const active = this.clipAxis !== 'none';
    if (active) {
      const n = new THREE.Vector3(
        this.clipAxis === 'x' ? 1 : 0,
        this.clipAxis === 'y' ? 1 : 0,
        this.clipAxis === 'z' ? 1 : 0
      );
      if (this.clipFlip) n.negate();
      this.clipPlane.set(n, this.clipFlip ? this.clipValue : -this.clipValue);

      // Position & size the hatched stencil cap plane and cyan guide frame
      const sz = this.partBBox.isEmpty()
        ? new THREE.Vector3(100, 100, 100)
        : this.partBBox.getSize(new THREE.Vector3());
      const capSpan = Math.max(sz.x, sz.y, sz.z) * 1.4 + 20;

      const planeCenter = this.partCenter.clone();
      planeCenter[this.clipAxis] = this.clipValue;

      const q = new THREE.Quaternion().setFromUnitVectors(new THREE.Vector3(0, 0, 1), n);
      this.sectionCapMesh.position.copy(planeCenter);
      this.sectionCapMesh.quaternion.copy(q);
      this.sectionCapMesh.scale.set(capSpan, capSpan, 1);
      // Keep hatch density consistent across part sizes (~2.5 mm pitch)
      const rep = Math.max(12, Math.round(capSpan / 4.5));
      this.sectionCapMesh.material.map.repeat.set(rep, rep);

      // Frame tightly fits the part's two orthogonal extents + 8 mm margin
      const frameW = (this.clipAxis === 'x' ? sz.y : sz.x) + 12;
      const frameH = (this.clipAxis === 'z' ? sz.y : sz.z) + 12;
      this.sectionFrame.position.copy(planeCenter);
      this.sectionFrame.quaternion.copy(q);
      if (this.clipAxis === 'x') this.sectionFrame.scale.set(sz.z + 12, sz.y + 12, 1);
      else if (this.clipAxis === 'y') this.sectionFrame.scale.set(sz.x + 12, sz.z + 12, 1);
      else this.sectionFrame.scale.set(sz.x + 12, sz.y + 12, 1);
    }

    const planes = this._activeClipPlanes();
    this.meshes.forEach(m => {
      m.material.clippingPlanes = planes;
      if (m.userData.stencilGroup) m.userData.stencilGroup.visible = m.visible && active && !this.xray;
    });
    this.edgeLines.forEach(l => { l.material.clippingPlanes = planes; });
    if (this.sectionCapMesh) this.sectionCapMesh.visible = active && !this.xray;
    if (this.sectionFrame) this.sectionFrame.visible = active && this.showSectionFrame;
  }

  alignToClipPlane() {
    if (this.clipAxis === 'none') return;
    // Look straight at the cut face (opposite of kept-side normal points into the solid,
    // so camera stands on the clipped side looking along +normal into the solid!)
    const n = this.clipPlane.normal.clone(); // points into kept side
    const camDir = n.clone().negate();       // camera sits on clipped side
    const target = this.partCenter.clone();
    target[this.clipAxis] = this.clipValue;

    const d = this.partRadius * 2.2;
    this.setOrtho(true);
    this.controls.target.copy(target);
    this.orthoCam.position.copy(target).addScaledVector(camDir, d);
    this.perspCam.position.copy(target).addScaledVector(camDir, d);
    if (Math.abs(camDir.z) > 0.99) {
      this.orthoCam.up.set(0, 1, 0);
    } else {
      this.orthoCam.up.set(0, 0, 1);
    }
    this.orthoCam.updateProjectionMatrix();
    this.controls.update();
  }

  _isClipped(pt) {
    if (this.clipAxis === 'none') return false;
    return this.clipPlane.distanceToPoint(pt) < -1e-3;
  }

  _updatePointer(e) {
    const rect = this.renderer.domElement.getBoundingClientRect();
    this.pointer.x = ((e.clientX - rect.left) / rect.width) * 2 - 1;
    this.pointer.y = -((e.clientY - rect.top) / rect.height) * 2 + 1;
  }

  _visibleMeshes() {
    return this.meshes.filter(m => m.visible);
  }

  _pickFace(e) {
    this._updatePointer(e);
    this.raycaster.setFromCamera(this.pointer, this.camera);
    const hits = this.raycaster.intersectObjects(this._visibleMeshes(), false);
    for (const h of hits) {
      if (this._isClipped(h.point)) continue;
      const topo = h.object.userData.topo;
      const fIdx = topo.triToFace ? topo.triToFace[h.faceIndex] : -1;
      if (fIdx < 0) continue;
      const faceInfo = topo.faceInfos[fIdx];
      return { mesh: h.object, faceInfo, point: h.point.clone(), normal: h.face?.normal?.clone() || faceInfo.normal.clone() };
    }
    return null;
  }

  _pickEdge(e) {
    this._updatePointer(e);
    const rect = this.renderer.domElement.getBoundingClientRect();
    const mx = e.clientX - rect.left;
    const my = e.clientY - rect.top;
    const maxPx = 11;

    // Also cast a surface ray so we prefer front-most edges facing the camera
    this.raycaster.setFromCamera(this.pointer, this.camera);
    const visMeshes = this._visibleMeshes();
    const surfHits = this.raycaster.intersectObjects(visMeshes, false).filter(h => !this._isClipped(h.point));
    const frontDist = surfHits.length ? surfHits[0].distance + 2.5 : Infinity;

    const pA = new THREE.Vector3(), pB = new THREE.Vector3();
    const sA = new THREE.Vector3(), sB = new THREE.Vector3();
    const camPos = this.camera.position;

    let best = null;
    let bestScore = Infinity;

    for (const mesh of visMeshes) {
      const { edgeInfos } = mesh.userData.topo;
      for (const edge of edgeInfos) {
        const pts = edge.pts;
        for (let i = 0; i < pts.length - 1; i++) {
          pA.copy(pts[i]); pB.copy(pts[i + 1]);
          if (this._isClipped(pA) && this._isClipped(pB)) continue;

          sA.copy(pA).project(this.camera);
          sB.copy(pB).project(this.camera);
          if ((sA.z < -1 || sA.z > 1) && (sB.z < -1 || sB.z > 1)) continue;

          const ax = (sA.x * 0.5 + 0.5) * rect.width;
          const ay = (-sA.y * 0.5 + 0.5) * rect.height;
          const bx = (sB.x * 0.5 + 0.5) * rect.width;
          const by = (-sB.y * 0.5 + 0.5) * rect.height;

          const vx = bx - ax, vy = by - ay;
          const len2 = vx * vx + vy * vy;
          let t = len2 > 1e-6 ? ((mx - ax) * vx + (my - ay) * vy) / len2 : 0;
          t = Math.max(0, Math.min(1, t));
          const px = ax + t * vx, py = ay + t * vy;
          const distPx = Math.hypot(mx - px, my - py);
          if (distPx > maxPx) continue;

          const hitPt = new THREE.Vector3().lerpVectors(pA, pB, t);
          if (this._isClipped(hitPt)) continue;
          const camDist = camPos.distanceTo(hitPt);
          // Penalize back-side edges behind the front surface unless in X-ray mode
          const occlusionPenalty = (!this.xray && camDist > frontDist) ? 500 : 0;
          const score = distPx + occlusionPenalty + camDist * 0.001;
          if (score < bestScore) {
            bestScore = score;
            best = { mesh, edgeInfo: edge, hitPt };
          }
        }
      }
    }
    return best;
  }

  _buildFaceHighlight(mesh, faceInfo, color, opacity = 0.45) {
    const srcPos = mesh.geometry.attributes.position.array;
    const srcIdx = mesh.geometry.index.array;
    const count = (faceInfo.last - faceInfo.first + 1) * 3;
    const verts = new Float32Array(count * 3);
    let o = 0;
    for (let t = faceInfo.first; t <= faceInfo.last; t++) {
      for (let k = 0; k < 3; k++) {
        const vi = srcIdx[t * 3 + k];
        verts[o++] = srcPos[vi * 3];
        verts[o++] = srcPos[vi * 3 + 1];
        verts[o++] = srcPos[vi * 3 + 2];
      }
    }
    const geo = new THREE.BufferGeometry();
    geo.setAttribute('position', new THREE.Float32BufferAttribute(verts, 3));
    geo.computeVertexNormals();
    const mat = new THREE.MeshBasicMaterial({
      color,
      transparent: true,
      opacity,
      side: THREE.DoubleSide,
      depthTest: true,
      polygonOffset: true,
      polygonOffsetFactor: -2,
      polygonOffsetUnits: -2,
    });
    return new THREE.Mesh(geo, mat);
  }

  _buildEdgeHighlight(edgeInfo, color, radius = 0.24) {
    const group = new THREE.Group();
    const pts = edgeInfo.pts;
    // Build thin cylindrical tube segments or curve tube for crisp visibility
    const curve = new THREE.CatmullRomCurve3(pts, false, 'centripetal', 0.0);
    const segs = Math.min(Math.max(pts.length * 2, 12), 180);
    const tubeGeo = new THREE.TubeGeometry(curve, segs, radius, 6, false);
    const mat = new THREE.MeshBasicMaterial({ color, depthTest: false, transparent: true, opacity: 0.92 });
    const tube = new THREE.Mesh(tubeGeo, mat);
    tube.renderOrder = 10;
    group.add(tube);
    return group;
  }

  _clearHover() {
    if (this.hoverObj) {
      this.overlayGroup.remove(this.hoverObj);
      this.hoverObj.traverse?.(o => { o.geometry?.dispose?.(); o.material?.dispose?.(); });
      this.hoverObj = null;
    }
    this.hoverData = null;
    this.cb.onHover?.(null);
  }

  _clearMeasureTemp() {
    this.measureStart = null;
    if (this.measureTempMarker) {
      this.overlayGroup.remove(this.measureTempMarker);
      this.measureTempMarker.geometry?.dispose?.();
      this.measureTempMarker.material?.dispose?.();
      this.measureTempMarker = null;
    }
  }

  _onPointerMove(e) {
    if (!this.meshes.length || this.mode === 'orbit') {
      this._clearHover();
      return;
    }
    if (this.mode === 'edge') {
      const pick = this._pickEdge(e);
      if (!pick) { this._clearHover(); return; }
      if (this.hoverData?.uid === pick.edgeInfo.uid) return;
      this._clearHover();
      const r = Math.max(this.partRadius * 0.0042, 0.14);
      this.hoverObj = this._buildEdgeHighlight(pick.edgeInfo, 0x06b6d4, r);
      this.overlayGroup.add(this.hoverObj);
      this.hoverData = { type: 'edge', uid: pick.edgeInfo.uid, pick };
      this.cb.onHover?.({
        type: 'EDGE',
        uid: pick.edgeInfo.uid,
        point: pick.edgeInfo.midpoint,
        extra: `len ${fmt(pick.edgeInfo.length)} mm | F${pick.edgeInfo.faceA}/F${pick.edgeInfo.faceB}${pick.edgeInfo.closed ? ' (loop)' : ''}`,
      });
    } else if (this.mode === 'face') {
      const pick = this._pickFace(e);
      if (!pick) { this._clearHover(); return; }
      if (this.hoverData?.uid !== pick.faceInfo.uid) {
        this._clearHover();
        this.hoverObj = this._buildFaceHighlight(pick.mesh, pick.faceInfo, 0x06b6d4, 0.42);
        this.overlayGroup.add(this.hoverObj);
        this.hoverData = { type: 'face', uid: pick.faceInfo.uid, pick };
      } else {
        this.hoverData.pick = pick;
      }
      this.cb.onHover?.({
        type: 'FACE',
        uid: pick.faceInfo.uid,
        point: pick.point,
        extra: `normal ${fmtPt(pick.normal)} | area ${fmt(pick.faceInfo.area, 1)} mm²`,
      });
    } else if (this.mode === 'body') {
      const pick = this._pickFace(e);
      if (!pick) { this._clearHover(); return; }
      const idx = pick.mesh.userData.meshIdx;
      const lbl = pick.mesh.userData.label;
      this.hoverData = { type: 'body', uid: `M${idx}`, pick };
      this.cb.onHover?.({
        type: 'BODY',
        uid: lbl,
        point: pick.point,
        extra: `Click to select · H to hide · Shift+Click multi-select`,
      });
    } else if (this.mode === 'measure') {
      const pick = this._pickFace(e);
      if (!pick) { this._clearHover(); return; }
      this._clearHover();
      const r = Math.max(this.partRadius * 0.008, 0.3);
      const geo = new THREE.SphereGeometry(r, 12, 12);
      const mat = new THREE.MeshBasicMaterial({ color: 0x10b981, depthTest: false });
      this.hoverObj = new THREE.Mesh(geo, mat);
      this.hoverObj.position.copy(pick.point);
      this.hoverObj.renderOrder = 15;
      this.overlayGroup.add(this.hoverObj);
      this.hoverData = { type: 'measure', pick };
      let extra = 'Click 1st point';
      if (this.measureStart) {
        const d = this.measureStart.distanceTo(pick.point);
        extra = `dist ${fmt(d)} mm (click 2nd point)`;
      }
      this.cb.onHover?.({ type: 'POINT', uid: 'Measure', point: pick.point, extra });
    }
  }

  _createPin(id, colorHex) {
    const el = document.createElement('div');
    el.className = 'pin-badge';
    el.style.background = colorHex;
    el.textContent = `#${id}`;
    this.pinLayerEl.appendChild(el);
    return el;
  }

  _onClick(e) {
    if (!this.meshes.length || this.mode === 'orbit') return;
    const multi = e.shiftKey;

    if (this.mode === 'edge') {
      const pick = this._pickEdge(e);
      if (!pick) {
        if (!multi) this.clearSelections();
        return;
      }
      const existing = this.selections.find(s => s.type === 'EDGE' && s.uid === pick.edgeInfo.uid);
      if (existing) {
        if (multi) { this.removeSelection(existing.id); return; }
        if (this.selections.length === 1) { this.cb.onFocusItem?.(existing.id); return; }
      }
      if (!multi) this.clearSelections();

      const id = this.nextSelId++;
      const r = Math.max(this.partRadius * 0.0048, 0.16);
      const hl = this._buildEdgeHighlight(pick.edgeInfo, 0xf97316, r);
      this.overlayGroup.add(hl);
      const pinEl = this._createPin(id, '#ea580c');
      this.selections.push({
        id,
        type: 'EDGE',
        uid: pick.edgeInfo.uid,
        anchor: pick.edgeInfo.midpoint.clone(),
        data: {
          midpoint: pick.edgeInfo.midpoint.clone(),
          start: pick.edgeInfo.start.clone(),
          end: pick.edgeInfo.end.clone(),
          length: pick.edgeInfo.length,
          closed: pick.edgeInfo.closed,
          faceA: pick.edgeInfo.faceA,
          faceB: pick.edgeInfo.faceB,
        },
        note: '',
        highlightObj: hl,
        pinEl,
      });
      this.cb.onSelectionsChange?.(this.selections);
    } else if (this.mode === 'face') {
      const pick = this._pickFace(e);
      if (!pick) {
        if (!multi) this.clearSelections();
        return;
      }
      const existing = this.selections.find(s => s.type === 'FACE' && s.uid === pick.faceInfo.uid);
      if (existing) {
        if (multi) { this.removeSelection(existing.id); return; }
        if (this.selections.length === 1) { this.cb.onFocusItem?.(existing.id); return; }
      }
      if (!multi) this.clearSelections();

      const id = this.nextSelId++;
      const hl = this._buildFaceHighlight(pick.mesh, pick.faceInfo, 0xf97316, 0.50);
      this.overlayGroup.add(hl);
      const pinEl = this._createPin(id, '#ea580c');
      this.selections.push({
        id,
        type: 'FACE',
        uid: pick.faceInfo.uid,
        anchor: pick.point.clone(),
        data: {
          point: pick.point.clone(),
          centroid: pick.faceInfo.centroid.clone(),
          normal: pick.normal.clone(),
          area: pick.faceInfo.area,
          bboxMin: pick.faceInfo.bbox.min.clone(),
          bboxMax: pick.faceInfo.bbox.max.clone(),
        },
        note: '',
        highlightObj: hl,
        pinEl,
      });
      this.cb.onSelectionsChange?.(this.selections);
    } else if (this.mode === 'body') {
      const pick = this._pickFace(e);
      if (!pick) {
        if (!multi) this.clearObjectSelection();
        return;
      }
      this.selectObject(pick.mesh.userData.meshIdx, multi);
    } else if (this.mode === 'measure') {
      const pick = this._pickFace(e);
      if (!pick) return;
      if (!this.measureStart) {
        if (!multi) this.clearSelections();
        this.measureStart = pick.point.clone();
        const r = Math.max(this.partRadius * 0.009, 0.35);
        this.measureTempMarker = new THREE.Mesh(
          new THREE.SphereGeometry(r, 12, 12),
          new THREE.MeshBasicMaterial({ color: 0x059669, depthTest: false })
        );
        this.measureTempMarker.position.copy(this.measureStart);
        this.measureTempMarker.renderOrder = 16;
        this.overlayGroup.add(this.measureTempMarker);
      } else {
        const p1 = this.measureStart.clone();
        const p2 = pick.point.clone();
        this._clearMeasureTemp();
        const id = this.nextSelId++;
        const grp = new THREE.Group();
        const r = Math.max(this.partRadius * 0.0085, 0.32);
        const sMat = new THREE.MeshBasicMaterial({ color: 0x059669, depthTest: false });
        const s1 = new THREE.Mesh(new THREE.SphereGeometry(r, 12, 12), sMat);
        const s2 = new THREE.Mesh(new THREE.SphereGeometry(r, 12, 12), sMat);
        s1.position.copy(p1); s2.position.copy(p2);
        s1.renderOrder = 16; s2.renderOrder = 16;
        const lGeo = new THREE.BufferGeometry().setFromPoints([p1, p2]);
        const line = new THREE.Line(lGeo, new THREE.LineBasicMaterial({ color: 0x10b981, depthTest: false }));
        line.renderOrder = 15;
        grp.add(s1, s2, line);
        this.overlayGroup.add(grp);

        const mid = new THREE.Vector3().lerpVectors(p1, p2, 0.5);
        const pinEl = this._createPin(id, '#059669');
        this.selections.push({
          id,
          type: 'MEASURE',
          uid: `D${id}`,
          anchor: mid,
          data: {
            p1, p2,
            dist: p1.distanceTo(p2),
            dx: p2.x - p1.x,
            dy: p2.y - p1.y,
            dz: p2.z - p1.z,
          },
          note: '',
          highlightObj: grp,
          pinEl,
        });
        this.cb.onSelectionsChange?.(this.selections);
      }
    }
  }

  setSelectionNote(id, note) {
    const s = this.selections.find(x => x.id === id);
    if (s) s.note = note;
  }

  removeSelection(id) {
    const idx = this.selections.findIndex(x => x.id === id);
    if (idx < 0) return;
    const [s] = this.selections.splice(idx, 1);
    if (s.highlightObj) {
      this.overlayGroup.remove(s.highlightObj);
      s.highlightObj.traverse?.(o => { o.geometry?.dispose?.(); o.material?.dispose?.(); });
    }
    s.pinEl?.remove();
    this.cb.onSelectionsChange?.(this.selections);
  }

  clearSelections() {
    while (this.selections.length) {
      this.removeSelection(this.selections[0].id);
    }
    this.nextSelId = 1;
    this._clearMeasureTemp();
  }

  buildAiPrompt() {
    const lines = [`CAD Edit Request — \`${this.currentPath}\` (raw SolidCraft world mm):`];
    if (!this.selections.length) {
      lines.push('- (No edges/faces selected yet)');
      return lines.join('\n');
    }
    for (const s of this.selections) {
      const note = s.note?.trim() ? ` — **${s.note.trim()}**` : '';
      if (s.type === 'EDGE') {
        const d = s.data;
        const ends = d.closed ? 'closed loop' : `${fmtPt(d.start)} -> ${fmtPt(d.end)}`;
        lines.push(`- \`#${s.id}\` **[EDGE]** \`mid=${fmtPt(d.midpoint)}\` (len \`${fmt(d.length)} mm\`, ${ends}, faces \`F${d.faceA}/F${d.faceB}\`)${note}`);
      } else if (s.type === 'FACE') {
        const d = s.data;
        lines.push(`- \`#${s.id}\` **[FACE]** \`pt=${fmtPt(d.point)}\` \`n=${fmtPt(d.normal)}\` (\`${s.uid}\`, area \`${fmt(d.area, 1)} mm²\`)${note}`);
      } else if (s.type === 'MEASURE') {
        const d = s.data;
        lines.push(`- \`#${s.id}\` **[MEASURE]** \`p1=${fmtPt(d.p1)}\` -> \`p2=${fmtPt(d.p2)}\` (\`dist=${fmt(d.dist)} mm\`, \`dX=${fmt(d.dx)}, dY=${fmt(d.dy)}, dZ=${fmt(d.dz)}\`)${note}`);
      }
    }
    return lines.join('\n');
  }

  captureScreenshotCanvas() {
    // Render immediately so WebGL buffer is fresh without needing preserveDrawingBuffer
    this.renderer.render(this.scene, this.camera);
    const glCanvas = this.renderer.domElement;
    const out = document.createElement('canvas');
    out.width = glCanvas.width;
    out.height = glCanvas.height;
    const ctx = out.getContext('2d');
    ctx.drawImage(glCanvas, 0, 0);

    // Composite active selection pin badges (#1, #2, ...) at projected screen coordinates
    const dpr = glCanvas.width / Math.max(1, this.wrapEl.clientWidth);
    const v = new THREE.Vector3();
    for (const s of this.selections) {
      v.copy(s.anchor).project(this.camera);
      if (v.z > 1) continue;
      const sx = (v.x * 0.5 + 0.5) * out.width;
      const sy = (-v.y * 0.5 + 0.5) * out.height;
      const label = `#${s.id}`;
      const color = s.type === 'EDGE' ? '#ea580c' : s.type === 'FACE' ? '#2563eb' : '#059669';
      const fontSize = Math.round(11 * dpr);
      ctx.font = `700 ${fontSize}px -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif`;
      const tw = ctx.measureText(label).width;
      const bw = Math.max(24 * dpr, tw + 12 * dpr);
      const bh = 22 * dpr;
      const bx = sx - bw / 2;
      const by = sy - bh / 2;
      const r = bh / 2;

      ctx.save();
      ctx.beginPath();
      ctx.roundRect(bx, by, bw, bh, r);
      ctx.fillStyle = color;
      ctx.fill();
      ctx.lineWidth = 2 * dpr;
      ctx.strokeStyle = '#ffffff';
      ctx.stroke();
      ctx.fillStyle = '#ffffff';
      ctx.textAlign = 'center';
      ctx.textBaseline = 'middle';
      ctx.fillText(label, sx, sy + 0.5 * dpr);
      ctx.restore();
    }

    // Subtle footer caption with part name (and section plane if active)
    const baseName = (this.currentPath || 'cad-view').split('/').pop();
    const clipInfo = this.clipAxis !== 'none'
      ? `  |  Section ${this.clipAxis.toUpperCase()} = ${fmt(this.clipValue, 1)} mm`
      : '';
    const caption = `${baseName}${clipInfo}`;
    const cFont = Math.round(12 * dpr);
    ctx.font = `600 ${cFont}px ui-monospace, SFMono-Regular, Menlo, monospace`;
    const cw = ctx.measureText(caption).width;
    const padX = 10 * dpr;
    const padY = 6 * dpr;
    const boxH = cFont + padY * 2;
    const boxX = 12 * dpr;
    const boxY = out.height - boxH - 12 * dpr;
    ctx.fillStyle = 'rgba(15, 23, 42, 0.78)';
    ctx.beginPath();
    ctx.roundRect(boxX, boxY, cw + padX * 2, boxH, 6 * dpr);
    ctx.fill();
    ctx.fillStyle = '#e2e8f0';
    ctx.textAlign = 'left';
    ctx.textBaseline = 'middle';
    ctx.fillText(caption, boxX + padX, boxY + boxH / 2);

    return out;
  }

  captureScreenshotDataUrl() {
    return this.captureScreenshotCanvas().toDataURL('image/png');
  }
}
