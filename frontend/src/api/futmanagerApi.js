const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8082/api';

async function request(path, options = {}) {
  const response = await fetch(`${API_URL}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  });

  const contentType = response.headers.get('content-type') || '';
  if (!contentType.includes('application/json') && response.status !== 204) {
    throw new Error(`La URL ${API_URL} no esta sirviendo la API de FutManager`);
  }

  if (!response.ok) {
    const error = await response.json().catch(() => ({
      message: 'Error desconocido en la peticion',
    }));
    throw new Error(error.message || error.error || 'Error en la peticion');
  }

  if (response.status === 204) {
    return null;
  }

  const text = await response.text();
  return text ? JSON.parse(text) : null;
}

function buildQuery(filters = {}) {
  const params = new URLSearchParams();
  Object.entries(filters).forEach(([key, value]) => {
    if (value !== undefined && value !== null && value !== '') {
      params.append(key, value);
    }
  });
  const query = params.toString();
  return query ? `?${query}` : '';
}

export function getJugadores(filters) {
  return request(`/jugadores${buildQuery(filters)}`);
}

export function createJugador(jugador) {
  return request('/jugadores', { method: 'POST', body: JSON.stringify(jugador) });
}

export function updateJugador(id, jugador) {
  return request(`/jugadores/${id}`, { method: 'PUT', body: JSON.stringify(jugador) });
}

export function deleteJugador(id) {
  return request(`/jugadores/${id}`, { method: 'DELETE' });
}

export function getEquipos() {
  return request('/equipos');
}

export function createEquipo(equipo) {
  return request('/equipos', { method: 'POST', body: JSON.stringify(equipo) });
}

export function updateEquipo(id, equipo) {
  return request(`/equipos/${id}`, { method: 'PUT', body: JSON.stringify(equipo) });
}

export function deleteEquipo(id) {
  return request(`/equipos/${id}`, { method: 'DELETE' });
}

export function getCartas() {
  return request('/cartas');
}

export function createCarta(carta) {
  return request('/cartas', { method: 'POST', body: JSON.stringify(carta) });
}

export function updateCarta(id, carta) {
  return request(`/cartas/${id}`, { method: 'PUT', body: JSON.stringify(carta) });
}

export function deleteCarta(id) {
  return request(`/cartas/${id}`, { method: 'DELETE' });
}

export function getAlineacionEquipo(equipoId) {
  return request(`/equipos/${equipoId}/alineacion`);
}

export function createAlineacion(alineacion) {
  return request('/alineaciones', { method: 'POST', body: JSON.stringify(alineacion) });
}

export function updateAlineacion(id, alineacion) {
  return request(`/alineaciones/${id}`, { method: 'PUT', body: JSON.stringify(alineacion) });
}

export function deleteAlineacion(id) {
  return request(`/alineaciones/${id}`, { method: 'DELETE' });
}

export function getTestResults() {
  return request('/test-results');
}
