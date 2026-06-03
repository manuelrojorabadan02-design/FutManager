import FutCard from '../components/FutCard.jsx';
import PlayerCard from '../components/PlayerCard.jsx';
import { averageRating } from '../utils/playerVisuals.js';

export default function Dashboard({ jugadores, equipos, cartas, onEditPlayer, onDeletePlayer, onOpen }) {
  const mediaAlta = jugadores.filter((jugador) => jugador.media >= 85).length;
  const mediaPlantilla = averageRating(jugadores);
  const mejores = jugadores.slice().sort((a, b) => b.media - a.media).slice(0, 3);
  const mejoresCartas = cartas.slice().sort((a, b) => b.valoracion - a.valoracion).slice(0, 3);
  const cartaPrincipal = mejoresCartas[0];
  const equiposOrdenados = equipos
    .slice()
    .sort((a, b) => Number(b.puntos || 0) - Number(a.puntos || 0) || Number(b.totalJugadores || 0) - Number(a.totalJugadores || 0));
  const equipoPrincipal = equiposOrdenados[0];
  const coberturaCartas = jugadores.length ? Math.round((cartas.length / jugadores.length) * 100) : 0;
  const maxPuntosEquipo = Math.max(...equipos.map((equipo) => equipo.puntos || 0), 1);

  return (
    <section className="dashboard">
      <div className="dashboard-hero">
        <div className="dashboard-copy">
          <span className="eyebrow">Centro de plantilla</span>
          <h1>FutManager</h1>
          <p>
            {jugadores.length
              ? `${jugadores.length} jugadores, ${cartas.length} cartas y una media de plantilla de ${mediaPlantilla}.`
              : 'Crea equipos, jugadores y cartas para empezar a medir tu plantilla.'}
          </p>
          <div className="hero-actions">
            <button type="button" onClick={() => onOpen('jugadores')}>Nuevo jugador</button>
            <button type="button" onClick={() => onOpen('alineaciones')}>Crear once</button>
            <button className="secondary" type="button" onClick={() => onOpen('cartas')}>Nueva carta</button>
          </div>
        </div>

        {cartaPrincipal ? (
          <FutCard carta={cartaPrincipal} jugadores={jugadores} compact />
        ) : (
          <div className="empty-feature">
            <strong>Sin cartas</strong>
            <span>Genera una carta para verla aqui.</span>
          </div>
        )}
      </div>

      <div className="metric-grid">
        <button className="metric-card" type="button" onClick={() => onOpen('jugadores')}>
          <strong>{jugadores.length}</strong>
          <span>Jugadores</span>
        </button>
        <button className="metric-card" type="button" onClick={() => onOpen('equipos')}>
          <strong>{equipos.length}</strong>
          <span>Equipos</span>
        </button>
        <button className="metric-card" type="button" onClick={() => onOpen('cartas')}>
          <strong>{coberturaCartas}%</strong>
          <span>Cobertura cartas</span>
        </button>
        <button className="metric-card" type="button" onClick={() => onOpen('alineaciones')}>
          <strong>{equipoPrincipal?.puntos ?? mediaAlta}</strong>
          <span>{equipoPrincipal ? 'Pts lider' : 'Media 85+'}</span>
        </button>
      </div>

      <div className="dashboard-layout">
        <section className="content-area">
          <div className="section-heading">
            <h2>Cartas destacadas</h2>
            <span>{mejoresCartas.length} visibles</span>
          </div>
          <div className="card-showcase-grid">
            {mejoresCartas.map((carta) => (
              <FutCard key={carta.id} carta={carta} jugadores={jugadores} />
            ))}
          </div>
        </section>

        <aside className="insight-panel">
          <div className="section-heading">
            <h2>Equipos</h2>
            <span>{equipoPrincipal?.nombre || 'Sin lider'}</span>
          </div>

          <div className="team-bars">
            {equiposOrdenados.map((equipo) => (
              <div className="team-bar" key={equipo.id}>
                <div>
                  <strong>{equipo.nombre}</strong>
                  <span>{equipo.puntos ?? 0} pts | {equipo.totalJugadores} jugadores</span>
                </div>
                <div className="bar-track" aria-hidden="true">
                  <span style={{ width: `${((equipo.puntos || 0) / maxPuntosEquipo) * 100}%` }} />
                </div>
              </div>
            ))}
          </div>
        </aside>
      </div>

      <div className="section-heading">
        <h2>Top jugadores</h2>
        <span>Por media</span>
      </div>
      <div className="player-grid">
        {mejores.map((jugador) => (
          <PlayerCard key={jugador.id} jugador={jugador} onEdit={onEditPlayer} onDelete={onDeletePlayer} />
        ))}
      </div>
    </section>
  );
}
