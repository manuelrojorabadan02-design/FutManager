import { getCardTier, getPlayerStats, getTopStat } from '../utils/playerVisuals.js';
import PlayerPortrait from './PlayerPortrait.jsx';

export default function PlayerCard({ jugador, onEdit, onDelete }) {
  const topStat = getTopStat(jugador);

  return (
    <article className={`player-card ${getCardTier(jugador.media)}`}>
      <div className="player-card-top">
        <div>
          <strong>{jugador.media}</strong>
          <span>{jugador.posicion}</span>
        </div>
        <small>{jugador.equipoNombre || 'Sin equipo'}</small>
      </div>

      <PlayerPortrait player={jugador} className="player-photo" />

      <div className="player-card-name">
        <h3>{jugador.nombre}</h3>
        {topStat && <p>Mejor atributo: {topStat.value} {topStat.label}</p>}
      </div>

      <div className="player-meta-row">
        <span>#{jugador.dorsal || '--'}</span>
        <span>{jugador.nacionalidad || 'Sin pais'}</span>
        <span>{jugador.edad ? `${jugador.edad} anos` : jugador.pieDominante || 'Sin perfil'}</span>
      </div>

      <div className="stats-grid">
        {getPlayerStats(jugador).map((stat) => (
          <span key={stat.label}>
            <strong>{stat.value}</strong>
            {stat.label}
          </span>
        ))}
        <span>
          <strong>{jugador.media}</strong>
          MED
        </span>
      </div>

      <div className="row-actions">
        <button type="button" onClick={() => onEdit(jugador)}>
          Editar
        </button>
        <button className="danger" type="button" onClick={() => onDelete(jugador.id)}>
          Borrar
        </button>
      </div>
    </article>
  );
}
