// ══════════════════════════════════════════════════════
//  SISTEMA DE GESTIÓN DE BIBLIOTECA - JavaScript App
// ══════════════════════════════════════════════════════

const API = '';  // misma URL base (Spring Boot sirve el frontend)

// ── Navegación SPA ────────────────────────────────────
function showPage(pageId) {
  document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));
  document.querySelectorAll('.navbar-nav a').forEach(a => a.classList.remove('active'));
  document.getElementById(pageId).classList.add('active');
  document.querySelector(`[data-page="${pageId}"]`)?.classList.add('active');

  if (pageId === 'page-dashboard') loadDashboard();
  if (pageId === 'page-libros')    loadLibros();
  if (pageId === 'page-revistas')  loadRevistas();
  if (pageId === 'page-dvds')      loadDvds();
  if (pageId === 'page-usuarios')  loadUsuarios();
  if (pageId === 'page-prestamos') loadPrestamos();
}

// ── Toast notifications ───────────────────────────────
function toast(msg, type = 'success') {
  const icons = { success: '✅', error: '❌', info: 'ℹ️' };
  const el = document.createElement('div');
  el.className = `toast ${type}`;
  el.innerHTML = `<span>${icons[type]}</span><span>${msg}</span>`;
  document.getElementById('toast-container').appendChild(el);
  setTimeout(() => el.remove(), 3500);
}

// ── API helpers ───────────────────────────────────────
async function apiFetch(url, options = {}) {
  try {
    const res = await fetch(API + url, {
      headers: { 'Content-Type': 'application/json' },
      ...options
    });
    if (res.status === 204) return null;
    const data = await res.json();
    if (!res.ok) throw new Error(data.mensaje || data.message || 'Error en la operación');
    return data;
  } catch (e) {
    throw e;
  }
}

// ── Modal helpers ─────────────────────────────────────
function openModal(id) {
  document.getElementById(id).classList.add('open');
}

function closeModal(id) {
  document.getElementById(id).classList.remove('open');
}

// ── Badge helpers ─────────────────────────────────────
function estadoBadge(estado) {
  const map = {
    DISPONIBLE:       'badge-green',
    PRESTADO:         'badge-blue',
    EN_MANTENIMIENTO: 'badge-yellow',
    DADO_DE_BAJA:     'badge-red',
    ACTIVO:           'badge-green',
    DEVUELTO:         'badge-gray',
    VENCIDO:          'badge-red',
  };
  return `<span class="badge ${map[estado] || 'badge-gray'}">${estado}</span>`;
}

// ══════════════════════════════════════════════════════
//  DASHBOARD
// ══════════════════════════════════════════════════════
async function loadDashboard() {
  try {
    const [libros, revistas, dvds, usuarios, prestamos] = await Promise.all([
      apiFetch('/api/libros'),
      apiFetch('/api/revistas'),
      apiFetch('/api/dvds'),
      apiFetch('/api/usuarios'),
      apiFetch('/api/prestamos')
    ]);

    document.getElementById('stat-libros').textContent    = libros.length;
    document.getElementById('stat-revistas').textContent  = revistas.length;
    document.getElementById('stat-dvds').textContent      = dvds.length;
    document.getElementById('stat-usuarios').textContent  = usuarios.length;

    const activos  = prestamos.filter(p => p.estado === 'ACTIVO').length;
    const vencidos = prestamos.filter(p => p.vencido).length;
    document.getElementById('stat-prestamos').textContent = activos;
    document.getElementById('stat-vencidos').textContent  = vencidos;

    // Últimos 5 préstamos
    const tbody = document.getElementById('dashboard-prestamos');
    const ultimos = prestamos.slice(-5).reverse();
    tbody.innerHTML = ultimos.length ? ultimos.map(p => `
      <tr>
        <td><strong>#${p.id}</strong></td>
        <td>${p.nombreUsuario}</td>
        <td>${p.tituloItem}</td>
        <td>${p.fechaDevolucionEsperada}</td>
        <td>${estadoBadge(p.estado)}</td>
      </tr>`).join('') :
      `<tr><td colspan="5" class="empty-state"><p>No hay préstamos registrados</p></td></tr>`;

  } catch (e) {
    toast('No se pudo conectar con el servidor', 'error');
  }
}

// ══════════════════════════════════════════════════════
//  LIBROS
// ══════════════════════════════════════════════════════
let librosData = [];

async function loadLibros() {
  try {
    librosData = await apiFetch('/api/libros');
    renderLibros(librosData);
  } catch (e) { toast(e.message, 'error'); }
}

function renderLibros(data) {
  const tbody = document.getElementById('libros-tbody');
  if (!data.length) {
    tbody.innerHTML = `<tr><td colspan="7">
      <div class="empty-state"><div class="empty-icon">📚</div><p>No hay libros registrados</p></div>
    </td></tr>`;
    return;
  }
  tbody.innerHTML = data.map(l => `
    <tr>
      <td><strong>${l.id}</strong></td>
      <td>${l.titulo}</td>
      <td>${l.autor}</td>
      <td><code>${l.isbn}</code></td>
      <td>${l.editorial}</td>
      <td>${estadoBadge(l.estado)}</td>
      <td>
        <button class="btn btn-warning btn-sm" onclick="editLibro(${l.id})">✏️</button>
        <button class="btn btn-danger btn-sm"  onclick="deleteLibro(${l.id})">🗑️</button>
      </td>
    </tr>`).join('');
}

function buscarLibro() {
  const q = document.getElementById('search-libro').value.toLowerCase();
  renderLibros(librosData.filter(l =>
    l.titulo.toLowerCase().includes(q) ||
    l.autor.toLowerCase().includes(q) ||
    l.isbn.toLowerCase().includes(q)));
}

function openLibroModal(libro = null) {
  document.getElementById('libro-form').reset();
  document.getElementById('libro-id').value = '';
  document.getElementById('libro-modal-title').textContent = libro ? 'Editar Libro' : 'Nuevo Libro';
  if (libro) {
    document.getElementById('libro-id').value              = libro.id;
    document.getElementById('libro-titulo').value          = libro.titulo;
    document.getElementById('libro-codigoCatalogo').value  = libro.codigoCatalogo;
    document.getElementById('libro-fechaPublicacion').value= libro.fechaPublicacion;
    document.getElementById('libro-autor').value           = libro.autor;
    document.getElementById('libro-editorial').value       = libro.editorial;
    document.getElementById('libro-numeroPaginas').value   = libro.numeroPaginas;
  }
  openModal('modal-libro');
}

async function editLibro(id) {
  const libro = librosData.find(l => l.id === id);
  if (libro) openLibroModal(libro);
}

async function saveLibro() {
  const id = document.getElementById('libro-id').value;
  // Genera un ISBN numérico válido de 13 dígitos a partir del código de catálogo
  const codigo = document.getElementById('libro-codigoCatalogo').value;
  const isbnAuto = '000' + codigo.replace(/\D/g, '').padStart(10, '0').slice(0, 10);

  const body = {
    titulo:           document.getElementById('libro-titulo').value,
    codigoCatalogo:   codigo,
    fechaPublicacion: document.getElementById('libro-fechaPublicacion').value,
    autor:            document.getElementById('libro-autor').value,
    isbn:             isbnAuto,
    editorial:        document.getElementById('libro-editorial').value,
    numeroPaginas:    parseInt(document.getElementById('libro-numeroPaginas').value) || null,
    genero:           'General',
  };
  try {
    if (id) {
      await apiFetch(`/api/libros/${id}`, { method: 'PUT', body: JSON.stringify(body) });
      toast('Libro actualizado correctamente');
    } else {
      await apiFetch('/api/libros', { method: 'POST', body: JSON.stringify(body) });
      toast('Libro registrado correctamente');
    }
    closeModal('modal-libro');
    loadLibros();
  } catch (e) { toast(e.message, 'error'); }
}

async function deleteLibro(id) {
  if (!confirm('¿Eliminar este libro?')) return;
  try {
    await apiFetch(`/api/libros/${id}`, { method: 'DELETE' });
    toast('Libro eliminado');
    loadLibros();
  } catch (e) { toast(e.message, 'error'); }
}

// ══════════════════════════════════════════════════════
//  REVISTAS
// ══════════════════════════════════════════════════════
let revistasData = [];

async function loadRevistas() {
  try {
    revistasData = await apiFetch('/api/revistas');
    renderRevistas(revistasData);
  } catch (e) { toast(e.message, 'error'); }
}

function renderRevistas(data) {
  const tbody = document.getElementById('revistas-tbody');
  if (!data.length) {
    tbody.innerHTML = `<tr><td colspan="6">
      <div class="empty-state"><div class="empty-icon">📰</div><p>No hay revistas registradas</p></div>
    </td></tr>`;
    return;
  }
  tbody.innerHTML = data.map(r => `
    <tr>
      <td><strong>${r.id}</strong></td>
      <td>${r.titulo}</td>
      <td>${r.editorial}</td>
      <td><code>${r.issn}</code></td>
      <td>${estadoBadge(r.estado)}</td>
      <td>
        <button class="btn btn-warning btn-sm" onclick="editRevista(${r.id})">✏️</button>
        <button class="btn btn-danger btn-sm"  onclick="deleteRevista(${r.id})">🗑️</button>
      </td>
    </tr>`).join('');
}

function openRevistaModal(revista = null) {
  document.getElementById('revista-form').reset();
  document.getElementById('revista-id').value = '';
  document.getElementById('revista-modal-title').textContent = revista ? 'Editar Revista' : 'Nueva Revista';
  if (revista) {
    document.getElementById('revista-id').value             = revista.id;
    document.getElementById('revista-titulo').value         = revista.titulo;
    document.getElementById('revista-codigoCatalogo').value = revista.codigoCatalogo;
    document.getElementById('revista-fechaPublicacion').value = revista.fechaPublicacion;
    document.getElementById('revista-editorial').value      = revista.editorial;
    document.getElementById('revista-numeroEdicion').value  = revista.numeroEdicion;
    document.getElementById('revista-issn').value           = revista.issn;
    document.getElementById('revista-tematica').value       = revista.tematica || '';
  }
  openModal('modal-revista');
}

async function editRevista(id) {
  const r = revistasData.find(r => r.id === id);
  if (r) openRevistaModal(r);
}

async function saveRevista() {
  const id = document.getElementById('revista-id').value;
  const body = {
    titulo:           document.getElementById('revista-titulo').value,
    codigoCatalogo:   document.getElementById('revista-codigoCatalogo').value,
    fechaPublicacion: document.getElementById('revista-fechaPublicacion').value,
    editorial:        document.getElementById('revista-editorial').value,
    numeroEdicion:    parseInt(document.getElementById('revista-numeroEdicion').value) || null,
    issn:             document.getElementById('revista-issn').value,
    tematica:         document.getElementById('revista-tematica').value,
  };
  try {
    if (id) {
      await apiFetch(`/api/revistas/${id}`, { method: 'PUT', body: JSON.stringify(body) });
      toast('Revista actualizada correctamente');
    } else {
      await apiFetch('/api/revistas', { method: 'POST', body: JSON.stringify(body) });
      toast('Revista registrada correctamente');
    }
    closeModal('modal-revista');
    loadRevistas();
  } catch (e) { toast(e.message, 'error'); }
}

async function deleteRevista(id) {
  if (!confirm('¿Eliminar esta revista?')) return;
  try {
    await apiFetch(`/api/revistas/${id}`, { method: 'DELETE' });
    toast('Revista eliminada');
    loadRevistas();
  } catch (e) { toast(e.message, 'error'); }
}

// ══════════════════════════════════════════════════════
//  DVDs
// ══════════════════════════════════════════════════════
let dvdsData = [];

async function loadDvds() {
  try {
    dvdsData = await apiFetch('/api/dvds');
    renderDvds(dvdsData);
  } catch (e) { toast(e.message, 'error'); }
}

function renderDvds(data) {
  const tbody = document.getElementById('dvds-tbody');
  if (!data.length) {
    tbody.innerHTML = `<tr><td colspan="6">
      <div class="empty-state"><div class="empty-icon">🎬</div><p>No hay DVDs registrados</p></div>
    </td></tr>`;
    return;
  }
  tbody.innerHTML = data.map(d => `
    <tr>
      <td><strong>${d.id}</strong></td>
      <td>${d.titulo}</td>
      <td>${d.director}</td>
      <td>${d.duracionMinutos} min</td>
      <td>${estadoBadge(d.estado)}</td>
      <td>
        <button class="btn btn-warning btn-sm" onclick="editDvd(${d.id})">✏️</button>
        <button class="btn btn-danger btn-sm"  onclick="deleteDvd(${d.id})">🗑️</button>
      </td>
    </tr>`).join('');
}

function openDvdModal(dvd = null) {
  document.getElementById('dvd-form').reset();
  document.getElementById('dvd-id').value = '';
  document.getElementById('dvd-modal-title').textContent = dvd ? 'Editar DVD' : 'Nuevo DVD';
  if (dvd) {
    document.getElementById('dvd-id').value             = dvd.id;
    document.getElementById('dvd-titulo').value         = dvd.titulo;
    document.getElementById('dvd-codigoCatalogo').value = dvd.codigoCatalogo;
    document.getElementById('dvd-fechaPublicacion').value = dvd.fechaPublicacion;
    document.getElementById('dvd-director').value       = dvd.director;
    document.getElementById('dvd-duracionMinutos').value= dvd.duracionMinutos;
    document.getElementById('dvd-genero').value         = dvd.genero || '';
    document.getElementById('dvd-idioma').value         = dvd.idioma || '';
    document.getElementById('dvd-clasificacion').value  = dvd.clasificacionEdad || '';
  }
  openModal('modal-dvd');
}

async function editDvd(id) {
  const d = dvdsData.find(d => d.id === id);
  if (d) openDvdModal(d);
}

async function saveDvd() {
  const id = document.getElementById('dvd-id').value;
  const body = {
    titulo:           document.getElementById('dvd-titulo').value,
    codigoCatalogo:   document.getElementById('dvd-codigoCatalogo').value,
    fechaPublicacion: document.getElementById('dvd-fechaPublicacion').value,
    director:         document.getElementById('dvd-director').value,
    duracionMinutos:  parseInt(document.getElementById('dvd-duracionMinutos').value) || null,
    genero:           document.getElementById('dvd-genero').value,
    idioma:           document.getElementById('dvd-idioma').value,
    clasificacionEdad:document.getElementById('dvd-clasificacion').value,
  };
  try {
    if (id) {
      await apiFetch(`/api/dvds/${id}`, { method: 'PUT', body: JSON.stringify(body) });
      toast('DVD actualizado correctamente');
    } else {
      await apiFetch('/api/dvds', { method: 'POST', body: JSON.stringify(body) });
      toast('DVD registrado correctamente');
    }
    closeModal('modal-dvd');
    loadDvds();
  } catch (e) { toast(e.message, 'error'); }
}

async function deleteDvd(id) {
  if (!confirm('¿Eliminar este DVD?')) return;
  try {
    await apiFetch(`/api/dvds/${id}`, { method: 'DELETE' });
    toast('DVD eliminado');
    loadDvds();
  } catch (e) { toast(e.message, 'error'); }
}

// ══════════════════════════════════════════════════════
//  USUARIOS
// ══════════════════════════════════════════════════════
let usuariosData = [];

async function loadUsuarios() {
  try {
    usuariosData = await apiFetch('/api/usuarios');
    renderUsuarios(usuariosData);
  } catch (e) { toast(e.message, 'error'); }
}

function renderUsuarios(data) {
  const tbody = document.getElementById('usuarios-tbody');
  if (!data.length) {
    tbody.innerHTML = `<tr><td colspan="6">
      <div class="empty-state"><div class="empty-icon">👤</div><p>No hay usuarios registrados</p></div>
    </td></tr>`;
    return;
  }
  tbody.innerHTML = data.map(u => `
    <tr>
      <td><strong>${u.id}</strong></td>
      <td>${u.nombreCompleto}</td>
      <td>${u.email}</td>
      <td>${u.numeroDocumento}</td>
      <td>${u.activo
        ? '<span class="badge badge-green">Activo</span>'
        : '<span class="badge badge-red">Inactivo</span>'}</td>
      <td>
        <button class="btn btn-warning btn-sm" onclick="editUsuario(${u.id})">✏️</button>
        ${u.activo
          ? `<button class="btn btn-secondary btn-sm" onclick="toggleUsuario(${u.id}, false)">🔒</button>`
          : `<button class="btn btn-success btn-sm"   onclick="toggleUsuario(${u.id}, true)">🔓</button>`}
        <button class="btn btn-danger btn-sm" onclick="deleteUsuario(${u.id})">🗑️</button>
      </td>
    </tr>`).join('');
}

function buscarUsuario() {
  const q = document.getElementById('search-usuario').value.toLowerCase();
  renderUsuarios(usuariosData.filter(u =>
    u.nombreCompleto.toLowerCase().includes(q) ||
    u.email.toLowerCase().includes(q) ||
    u.numeroDocumento.toLowerCase().includes(q)));
}

function openUsuarioModal(usuario = null) {
  document.getElementById('usuario-form').reset();
  document.getElementById('usuario-id').value = '';
  document.getElementById('usuario-modal-title').textContent = usuario ? 'Editar Usuario' : 'Nuevo Usuario';
  if (usuario) {
    document.getElementById('usuario-id').value             = usuario.id;
    document.getElementById('usuario-nombre').value         = usuario.nombre;
    document.getElementById('usuario-apellido').value       = usuario.apellido;
    document.getElementById('usuario-email').value          = usuario.email;
    document.getElementById('usuario-documento').value      = usuario.numeroDocumento;
    document.getElementById('usuario-telefono').value       = usuario.telefono || '';
  }
  openModal('modal-usuario');
}

async function editUsuario(id) {
  const u = usuariosData.find(u => u.id === id);
  if (u) openUsuarioModal(u);
}

async function saveUsuario() {
  const id = document.getElementById('usuario-id').value;
  const body = {
    nombre:          document.getElementById('usuario-nombre').value,
    apellido:        document.getElementById('usuario-apellido').value,
    email:           document.getElementById('usuario-email').value,
    numeroDocumento: document.getElementById('usuario-documento').value,
    telefono:        document.getElementById('usuario-telefono').value,
  };
  try {
    if (id) {
      await apiFetch(`/api/usuarios/${id}`, { method: 'PUT', body: JSON.stringify(body) });
      toast('Usuario actualizado correctamente');
    } else {
      await apiFetch('/api/usuarios', { method: 'POST', body: JSON.stringify(body) });
      toast('Usuario registrado correctamente');
    }
    closeModal('modal-usuario');
    loadUsuarios();
  } catch (e) { toast(e.message, 'error'); }
}

async function toggleUsuario(id, activar) {
  try {
    const url = activar ? `/api/usuarios/${id}/activar` : `/api/usuarios/${id}/desactivar`;
    await apiFetch(url, { method: 'PATCH' });
    toast(activar ? 'Usuario activado' : 'Usuario desactivado');
    loadUsuarios();
  } catch (e) { toast(e.message, 'error'); }
}

async function deleteUsuario(id) {
  if (!confirm('¿Eliminar este usuario?')) return;
  try {
    await apiFetch(`/api/usuarios/${id}`, { method: 'DELETE' });
    toast('Usuario eliminado');
    loadUsuarios();
  } catch (e) { toast(e.message, 'error'); }
}

// ══════════════════════════════════════════════════════
//  PRÉSTAMOS
// ══════════════════════════════════════════════════════
let prestamosData = [];

async function loadPrestamos() {
  try {
    prestamosData = await apiFetch('/api/prestamos');
    renderPrestamos(prestamosData);
    await cargarSelectsPrestamo();
  } catch (e) { toast(e.message, 'error'); }
}

function renderPrestamos(data) {
  const tbody = document.getElementById('prestamos-tbody');
  if (!data.length) {
    tbody.innerHTML = `<tr><td colspan="7">
      <div class="empty-state"><div class="empty-icon">📋</div><p>No hay préstamos registrados</p></div>
    </td></tr>`;
    return;
  }
  tbody.innerHTML = data.map(p => `
    <tr>
      <td><strong>#${p.id}</strong></td>
      <td>${p.nombreUsuario}</td>
      <td>${p.tituloItem} <small class="badge badge-gray">${p.categoriaItem}</small></td>
      <td>${p.fechaPrestamo}</td>
      <td>${p.fechaDevolucionEsperada}</td>
      <td>${estadoBadge(p.vencido && p.estado === 'ACTIVO' ? 'VENCIDO' : p.estado)}</td>
      <td>
        ${p.estado === 'ACTIVO'
          ? `<button class="btn btn-success btn-sm" onclick="devolverPrestamo(${p.id})">↩️ Devolver</button>`
          : ''}
      </td>
    </tr>`).join('');
}

async function cargarSelectsPrestamo() {
  try {
    const [usuarios, libros, revistas, dvds] = await Promise.all([
      apiFetch('/api/usuarios/activos'),
      apiFetch('/api/libros/disponibles'),
      apiFetch('/api/revistas/disponibles'),
      apiFetch('/api/dvds/disponibles'),
    ]);

    const selectUsuario = document.getElementById('prestamo-usuario');
    selectUsuario.innerHTML = '<option value="">Seleccionar usuario...</option>' +
      usuarios.map(u => `<option value="${u.id}">${u.nombreCompleto} (${u.numeroDocumento})</option>`).join('');

    const selectItem = document.getElementById('prestamo-item');
    const librosOpts   = libros.map(l  => `<option value="${l.id}">📚 ${l.titulo} - ${l.autor}</option>`).join('');
    const revistasOpts = revistas.map(r => `<option value="${r.id}">📰 ${r.titulo} - Ed.${r.numeroEdicion}</option>`).join('');
    const dvdsOpts     = dvds.map(d     => `<option value="${d.id}">🎬 ${d.titulo} - ${d.director}</option>`).join('');
    selectItem.innerHTML = '<option value="">Seleccionar ítem disponible...</option>' +
      (librosOpts ? `<optgroup label="📚 Libros">${librosOpts}</optgroup>` : '') +
      (revistasOpts ? `<optgroup label="📰 Revistas">${revistasOpts}</optgroup>` : '') +
      (dvdsOpts ? `<optgroup label="🎬 DVDs">${dvdsOpts}</optgroup>` : '');
  } catch (e) { /* silencioso */ }
}

async function savePrestamo() {
  const body = {
    usuarioId:    parseInt(document.getElementById('prestamo-usuario').value),
    itemId:       parseInt(document.getElementById('prestamo-item').value),
    observaciones:document.getElementById('prestamo-obs').value,
  };
  if (!body.usuarioId || !body.itemId) {
    toast('Selecciona un usuario y un ítem', 'error');
    return;
  }
  try {
    await apiFetch('/api/prestamos', { method: 'POST', body: JSON.stringify(body) });
    toast('Préstamo registrado correctamente');
    closeModal('modal-prestamo');
    loadPrestamos();
  } catch (e) { toast(e.message, 'error'); }
}

async function devolverPrestamo(id) {
  if (!confirm('¿Registrar la devolución de este préstamo?')) return;
  try {
    await apiFetch(`/api/prestamos/${id}/devolver`, { method: 'PATCH' });
    toast('Devolución registrada correctamente');
    loadPrestamos();
  } catch (e) { toast(e.message, 'error'); }
}

// ── Init ──────────────────────────────────────────────
document.addEventListener('DOMContentLoaded', () => {
  showPage('page-dashboard');
});
