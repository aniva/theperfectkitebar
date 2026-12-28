// Universal Light-Studio 3D STEP Viewer (Three.js + occt-import-js)
import * as THREE from 'https://esm.sh/three@0.168.0';
import { OrbitControls } from 'https://esm.sh/three@0.168.0/examples/jsm/controls/OrbitControls.js';
import { RoomEnvironment } from 'https://esm.sh/three@0.168.0/examples/jsm/environments/RoomEnvironment.js';

const REPO_ROOT_REL = '../../';
const MEDIA_LFS_BASE = 'https://media.githubusercontent.com/media/aniva/theperfectkitebar/main/';

function isLfsPointer(bytes) {
  if (!bytes || bytes.length > 512) return false;
  const text = new TextDecoder().decode(bytes.subarray(0, 48));
  return text.startsWith('version https://git-lfs.github.com/spec/v1');
}

function buildBrepEdgesGeometry(occtMesh) {
  const faces = occtMesh.brep_faces;
  const pos = occtMesh.attributes && occtMesh.attributes.position && occtMesh.attributes.position.array;
  const idx = occtMesh.index && occtMesh.index.array;
  if (!faces || !faces.length || !pos || !idx) return null;
  const edgeMap = new Map();
  for (let f = 0; f < faces.length; f++) {
    const { first, last } = faces[f];
    for (let t = first; t <= last; t++) {
      const a = idx[t * 3], b = idx[t * 3 + 1], c = idx[t * 3 + 2];
      const pairs = [[a, b], [b, c], [c, a]];
      for (let k = 0; k < 3; k++) {
        const u = Math.min(pairs[k][0], pairs[k][1]);
        const v = Math.max(pairs[k][0], pairs[k][1]);
        const key = u * 4294967296 + v;
        const prev = edgeMap.get(key);
        if (prev === undefined) edgeMap.set(key, f);
        else if (prev !== f) edgeMap.set(key, -1);
      }
    }
  }
  const segs = [];
  for (const [key, val] of edgeMap.entries()) {
    if (val !== -1) continue;
    const v = key % 4294967296;
    const u = (key - v) / 4294967296;
    segs.push(pos[u * 3], pos[u * 3 + 1], pos[u * 3 + 2], pos[v * 3], pos[v * 3 + 1], pos[v * 3 + 2]);
  }
  if (!segs.length) return null;
  const geo = new THREE.BufferGeometry();
  geo.setAttribute('position', new THREE.Float32BufferAttribute(segs, 3));
  return geo;
}

export class PartViewer3D {
  constructor(wrapEl, statusEl, hudEl) {
    this.wrapEl = wrapEl;
    this.statusEl = statusEl;
    this.hudEl = hudEl;
    this.occtPromise = null;
    this.currentGroup = null;
    this.edgeLines = [];
    this.showEdges = true;
    this.wireframe = false;
    this.cache = new Map();
    this.loadSeq = 0;

    this.scene = new THREE.Scene();
    this.camera = new THREE.PerspectiveCamera(36, 1, 0.2, 4000);
    this.camera.position.set(120, -140, 100);
    this.camera.up.set(0, 0, 1);

    this.renderer = new THREE.WebGLRenderer({ antialias: true, alpha: true });
    this.renderer.setPixelRatio(Math.min(window.devicePixelRatio, 2));
    this.renderer.toneMapping = THREE.ACESFilmicToneMapping;
    this.renderer.toneMappingExposure = 1.05;
    wrapEl.appendChild(this.renderer.domElement);

    const pmrem = new THREE.PMREMGenerator(this.renderer);
    this.scene.environment = pmrem.fromScene(new RoomEnvironment(), 0.04).texture;

    const key = new THREE.DirectionalLight(0xffffff, 1.3);
    key.position.set(160, -200, 260);
    this.scene.add(key);
    const fill = new THREE.DirectionalLight(0xe2e8f0, 0.8);
    fill.position.set(-180, 160, 140);
    this.scene.add(fill);
    this.scene.add(new THREE.AmbientLight(0xffffff, 0.45));

    this.controls = new OrbitControls(this.camera, this.renderer.domElement);
    this.controls.enableDamping = true;
    this.controls.dampingFactor = 0.08;

    this.resize();
    window.addEventListener('resize', () => this.resize());
    this.animate();
  }

  resize() {
    const w = this.wrapEl.clientWidth || 640;
    const h = this.wrapEl.clientHeight || 420;
    this.camera.aspect = w / h;
    this.camera.updateProjectionMatrix();
    this.renderer.setSize(w, h);
  }

  animate() {
    requestAnimationFrame(() => this.animate());
    this.controls.update();
    this.renderer.render(this.scene, this.camera);
  }

  setStatus(msg, hidden = false) {
    if (!this.statusEl) return;
    this.statusEl.textContent = msg;
    this.statusEl.classList.toggle('hidden', hidden);
  }

  setEdgesVisible(on) {
    this.showEdges = on;
    this.edgeLines.forEach(l => { l.visible = on; });
  }

  setWireframe(on) {
    this.wireframe = on;
    if (!this.currentGroup) return;
    this.currentGroup.traverse(obj => {
      if (obj.isMesh && obj.material) obj.material.wireframe = on;
    });
  }

  resetCamera() {
    if (!this.currentGroup) return;
    const box = new THREE.Box3().setFromObject(this.currentGroup);
    if (box.isEmpty()) return;
    const size = box.getSize(new THREE.Vector3());
    const center = box.getCenter(new THREE.Vector3());
    const radius = Math.max(size.length() * 0.5, 5);
    const dist = (radius / Math.sin((this.camera.fov * Math.PI) / 360)) * 1.15;
    this.controls.target.copy(center);
    this.camera.position.set(center.x + dist * 0.62, center.y - dist * 0.72, center.z + dist * 0.45);
    this.controls.update();
  }

  async ensureOcct() {
    if (!this.occtPromise) this.occtPromise = window.occtimportjs();
    return this.occtPromise;
  }

  async loadStep(repoStepPath, onResolvedUrl) {
    const seq = ++this.loadSeq;
    this.setStatus(`Loading ${repoStepPath.split('/').pop()}…`, false);
    if (this.currentGroup) {
      this.scene.remove(this.currentGroup);
      this.currentGroup = null;
      this.edgeLines = [];
    }

    try {
      let cached = this.cache.get(repoStepPath);
      if (!cached) {
        const [occt, resp] = await Promise.all([
          this.ensureOcct(),
          fetch(REPO_ROOT_REL + repoStepPath, { cache: 'no-store' })
        ]);
        if (seq !== this.loadSeq) return;
        if (!resp.ok) throw new Error(`HTTP ${resp.status}`);
        let bytes = new Uint8Array(await resp.arrayBuffer());
        if (seq !== this.loadSeq) return;
        let resolvedUrl = REPO_ROOT_REL + repoStepPath;

        if (isLfsPointer(bytes)) {
          this.setStatus(`Fetching LFS model ${repoStepPath.split('/').pop()}…`, false);
          resolvedUrl = MEDIA_LFS_BASE + repoStepPath;
          const lfsResp = await fetch(resolvedUrl, { cache: 'no-store' });
          if (seq !== this.loadSeq) return;
          if (!lfsResp.ok) throw new Error(`LFS HTTP ${lfsResp.status}`);
          bytes = new Uint8Array(await lfsResp.arrayBuffer());
          if (seq !== this.loadSeq) return;
        }

        this.setStatus('Tessellating CAD model…', false);
        const res = occt.ReadStepFile(bytes, { linearUnit: 'millimeter', linearDeflection: 0.08, angularDeflection: 0.18 });
        cached = { res, resolvedUrl };
        this.cache.set(repoStepPath, cached);
      }

      if (seq !== this.loadSeq) return;
      if (this.currentGroup) {
        this.scene.remove(this.currentGroup);
        this.currentGroup = null;
        this.edgeLines = [];
      }
      if (onResolvedUrl) onResolvedUrl(cached.resolvedUrl);
      const { res } = cached;

      const group = new THREE.Group();
      const matBody = new THREE.MeshPhysicalMaterial({
        color: 0x9ca3af,
        metalness: 0.3,
        roughness: 0.36,
        clearcoat: 0.1,
        wireframe: this.wireframe,
        side: THREE.DoubleSide
      });
      const matEdge = new THREE.LineBasicMaterial({ color: 0x1f2937, transparent: true, opacity: 0.55 });

      for (const m of res.meshes || []) {
        const geo = new THREE.BufferGeometry();
        geo.setAttribute('position', new THREE.Float32BufferAttribute(m.attributes.position.array, 3));
        if (m.attributes.normal) {
          geo.setAttribute('normal', new THREE.Float32BufferAttribute(m.attributes.normal.array, 3));
        }
        if (m.index) geo.setIndex(Array.from(m.index.array));
        if (!m.attributes.normal) geo.computeVertexNormals();

        const mesh = new THREE.Mesh(geo, matBody);
        group.add(mesh);

        const edgesGeo = buildBrepEdgesGeometry(m) || new THREE.EdgesGeometry(geo, 22);
        const line = new THREE.LineSegments(edgesGeo, matEdge);
        line.visible = this.showEdges;
        mesh.add(line);
        this.edgeLines.push(line);
      }

      this.currentGroup = group;
      this.scene.add(group);
      this.resetCamera();

      const box = new THREE.Box3().setFromObject(group);
      const sz = box.getSize(new THREE.Vector3());
      if (this.hudEl) {
        this.hudEl.textContent = `${repoStepPath.split('/').pop()}  •  ${sz.x.toFixed(1)} × ${sz.y.toFixed(1)} × ${sz.z.toFixed(1)} mm`;
      }
      this.setStatus('', true);
    } catch (err) {
      if (seq !== this.loadSeq) return;
      this.setStatus(`Failed to load STEP: ${err.message}`, false);
    }
  }
}
