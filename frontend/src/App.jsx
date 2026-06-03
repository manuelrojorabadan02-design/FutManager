import { useEffect, useMemo, useState } from 'react';
import {
  createCarta,
  createEquipo,
  createJugador,
  createAlineacion,
  deleteAlineacion,
  deleteCarta,
  deleteEquipo,
  deleteJugador,
  getAlineacionEquipo,
  getCartas,
  getEquipos,
  getJugadores,
  updateAlineacion,
  updateCarta,
  updateEquipo,
  updateJugador,
} from './api/futmanagerApi.js';
import CardFutForm from './components/CardFutForm.jsx';
import CardFutList from './components/CardFutList.jsx';
import LineupManager from './components/LineupManager.jsx';
import Navbar from './components/Navbar.jsx';
import PlayerForm from './components/PlayerForm.jsx';
import PlayerList from './components/PlayerList.jsx';
import TeamForm from './components/TeamForm.jsx';
import TeamList from './components/TeamList.jsx';
import TestResultsPanel from './components/TestResultsPanel.jsx';
import Dashboard from './pages/Dashboard.jsx';

const emptyJugador = {
  nombre: '',
  posicion: 'MC',
  media: 80,
  ritmo: 80,
  tiro: 75,
  pase: 78,
  regate: 78,
  defensa: 65,
  fisico: 76,
  edad: '',
  nacionalidad: '',
  fotoUrl: '',
  pieDominante: 'Derecho',
  alturaCm: '',
  dorsal: '',
  equipoId: '',
};

const emptyEquipo = {
  nombre: '',
  liga: 'Liga Norte',
  pais: 'Espana',
  estadio: '',
  imagenUrl: '',
  partidosJugados: '',
  victorias: '',
  empates: '',
  derrotas: '',
  golesFavor: '',
  golesContra: '',
  puntos: '',
  valoracionMedia: '',
  formacionRecomendada: '4-3-3',
};

const emptyCarta = {
  rareza: 'Oro',
  colorVisual: 'dorado',
  valoracion: 80,
  estiloCarta: 'equilibrada',
  jugadorId: '',
};

const jugadorNumberFields = ['media', 'ritmo', 'tiro', 'pase', 'regate', 'defensa', 'fisico'];
const jugadorOptionalNumberFields = ['edad', 'alturaCm', 'dorsal'];
const equipoOptionalNumberFields = [
  'partidosJugados',
  'victorias',
  'empates',
  'derrotas',
  'golesFavor',
  'golesContra',
  'puntos',
  'valoracionMedia',
];

function toOptionalNumber(value) {
  return value === '' || value === null || value === undefined ? null : Number(value);
}

export default function App() {
  const [activeView, setActiveView] = useState('dashboard');
  const [jugadores, setJugadores] = useState([]);
  const [equipos, setEquipos] = useState([]);
  const [cartas, setCartas] = useState([]);
  const [filters, setFilters] = useState({ posicion: '', mediaMin: '', equipoId: '' });
  const [jugadorForm, setJugadorForm] = useState(emptyJugador);
  const [equipoForm, setEquipoForm] = useState(emptyEquipo);
  const [cartaForm, setCartaForm] = useState(emptyCarta);
  const [editingJugadorId, setEditingJugadorId] = useState(null);
  const [editingEquipoId, setEditingEquipoId] = useState(null);
  const [editingCartaId, setEditingCartaId] = useState(null);
  const [message, setMessage] = useState('');
  const [loading, setLoading] = useState(true);

  const lineupApi = useMemo(
    () => ({ getAlineacionEquipo, createAlineacion, updateAlineacion, deleteAlineacion }),
    []
  );

  const visibleJugadores = useMemo(
    () =>
      jugadores.filter((jugador) => {
        const matchPosicion = !filters.posicion || jugador.posicion?.toLowerCase() === filters.posicion.toLowerCase();
        const matchMedia = !filters.mediaMin || Number(jugador.media || 0) >= Number(filters.mediaMin);
        const matchEquipo = !filters.equipoId || String(jugador.equipoId) === String(filters.equipoId);
        return matchPosicion && matchMedia && matchEquipo;
      }),
    [jugadores, filters]
  );

  const loadAll = async () => {
    setLoading(true);
    try {
      setMessage('');
      const [nextJugadores, nextEquipos, nextCartas] = await Promise.all([
        getJugadores(),
        getEquipos(),
        getCartas(),
      ]);
      setJugadores(nextJugadores);
      setEquipos(nextEquipos);
      setCartas(nextCartas);
    } catch (exception) {
      setMessage(exception.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadAll();
  }, []);

  const resetJugador = () => {
    setJugadorForm(emptyJugador);
    setEditingJugadorId(null);
  };

  const resetEquipo = () => {
    setEquipoForm(emptyEquipo);
    setEditingEquipoId(null);
  };

  const resetCarta = () => {
    setCartaForm(emptyCarta);
    setEditingCartaId(null);
  };

  const saveJugador = async (event) => {
    event.preventDefault();
    const payload = {
      ...jugadorForm,
      equipoId: Number(jugadorForm.equipoId),
      ...Object.fromEntries(jugadorNumberFields.map((field) => [field, Number(jugadorForm[field])])),
      ...Object.fromEntries(
        jugadorOptionalNumberFields.map((field) => [field, toOptionalNumber(jugadorForm[field])])
      ),
    };
    try {
      editingJugadorId ? await updateJugador(editingJugadorId, payload) : await createJugador(payload);
      resetJugador();
      await loadAll();
      setActiveView('jugadores');
    } catch (exception) {
      setMessage(exception.message);
    }
  };

  const saveEquipo = async (event) => {
    event.preventDefault();
    const payload = {
      ...equipoForm,
      ...Object.fromEntries(equipoOptionalNumberFields.map((field) => [field, toOptionalNumber(equipoForm[field])])),
    };
    try {
      editingEquipoId ? await updateEquipo(editingEquipoId, payload) : await createEquipo(payload);
      resetEquipo();
      await loadAll();
      setActiveView('equipos');
    } catch (exception) {
      setMessage(exception.message);
    }
  };

  const saveCarta = async (event) => {
    event.preventDefault();
    const payload = { ...cartaForm, jugadorId: Number(cartaForm.jugadorId) };
    try {
      editingCartaId ? await updateCarta(editingCartaId, payload) : await createCarta(payload);
      resetCarta();
      await loadAll();
      setActiveView('cartas');
    } catch (exception) {
      setMessage(exception.message);
    }
  };

  const editJugador = (jugador) => {
    setJugadorForm({
      ...emptyJugador,
      ...jugador,
      equipoId: jugador.equipoId || '',
      regate: jugador.regate ?? jugador.pase ?? 75,
      edad: jugador.edad ?? '',
      nacionalidad: jugador.nacionalidad || '',
      fotoUrl: jugador.fotoUrl || '',
      pieDominante: jugador.pieDominante || 'Derecho',
      alturaCm: jugador.alturaCm ?? '',
      dorsal: jugador.dorsal ?? '',
    });
    setEditingJugadorId(jugador.id);
    setActiveView('jugadores');
  };

  const editEquipo = (equipo) => {
    setEquipoForm({
      ...emptyEquipo,
      nombre: equipo.nombre || '',
      liga: equipo.liga || '',
      pais: equipo.pais || '',
      estadio: equipo.estadio || '',
      imagenUrl: equipo.imagenUrl || '',
      partidosJugados: equipo.partidosJugados ?? '',
      victorias: equipo.victorias ?? '',
      empates: equipo.empates ?? '',
      derrotas: equipo.derrotas ?? '',
      golesFavor: equipo.golesFavor ?? '',
      golesContra: equipo.golesContra ?? '',
      puntos: equipo.puntos ?? '',
      valoracionMedia: equipo.valoracionMedia ?? '',
      formacionRecomendada: equipo.formacionRecomendada || '4-3-3',
    });
    setEditingEquipoId(equipo.id);
    setActiveView('equipos');
  };

  const editCarta = (carta) => {
    setCartaForm({
      rareza: carta.rareza || '',
      colorVisual: carta.colorVisual || '',
      valoracion: carta.valoracion || 80,
      estiloCarta: carta.estiloCarta || '',
      jugadorId: carta.jugadorId || '',
    });
    setEditingCartaId(carta.id);
    setActiveView('cartas');
  };

  const removeJugador = async (id) => {
    try {
      await deleteJugador(id);
      await loadAll();
    } catch (exception) {
      setMessage(exception.message);
    }
  };

  const removeEquipo = async (id) => {
    try {
      await deleteEquipo(id);
      await loadAll();
    } catch (exception) {
      setMessage(exception.message);
    }
  };

  const removeCarta = async (id) => {
    try {
      await deleteCarta(id);
      await loadAll();
    } catch (exception) {
      setMessage(exception.message);
    }
  };

  return (
    <div className="app-shell">
      <Navbar activeView={activeView} onChangeView={setActiveView} />

      {message && <div className="alert error">{message}</div>}
      {loading && <div className="loading-bar" />}

      {activeView === 'dashboard' && (
        <Dashboard
          jugadores={jugadores}
          equipos={equipos}
          cartas={cartas}
          onEditPlayer={editJugador}
          onDeletePlayer={removeJugador}
          onOpen={setActiveView}
        />
      )}

      {activeView === 'jugadores' && (
        <div className="two-column">
          <PlayerForm
            value={jugadorForm}
            equipos={equipos}
            editingId={editingJugadorId}
            onChange={setJugadorForm}
            onSubmit={saveJugador}
            onCancel={resetJugador}
          />
          <PlayerList
            jugadores={visibleJugadores}
            equipos={equipos}
            filters={filters}
            onFiltersChange={setFilters}
            onEdit={editJugador}
            onDelete={removeJugador}
          />
        </div>
      )}

      {activeView === 'equipos' && (
        <div className="two-column">
          <TeamForm
            value={equipoForm}
            editingId={editingEquipoId}
            onChange={setEquipoForm}
            onSubmit={saveEquipo}
            onCancel={resetEquipo}
          />
          <TeamList equipos={equipos} onEdit={editEquipo} onDelete={removeEquipo} />
        </div>
      )}

      {activeView === 'alineaciones' && (
        <LineupManager
          equipos={equipos}
          jugadores={jugadores}
          cartas={cartas}
          api={lineupApi}
          onMessage={setMessage}
          onReload={loadAll}
        />
      )}

      {activeView === 'cartas' && (
        <div className="two-column">
          <CardFutForm
            value={cartaForm}
            jugadores={jugadores}
            editingId={editingCartaId}
            onChange={setCartaForm}
            onSubmit={saveCarta}
            onCancel={resetCarta}
          />
          <CardFutList cartas={cartas} jugadores={jugadores} onEdit={editCarta} onDelete={removeCarta} />
        </div>
      )}

      {activeView === 'tests' && <TestResultsPanel />}
    </div>
  );
}
