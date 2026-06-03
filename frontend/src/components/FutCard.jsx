import {
  findPlayerForCard,
  getCardTheme,
  getCardTier,
  getPlayerStats,
} from '../utils/playerVisuals.js';
import PlayerPortrait from './PlayerPortrait.jsx';

export default function FutCard({ carta, jugadores = [], compact = false, onEdit, onDelete }) {
  const jugador = findPlayerForCard(carta, jugadores);
  const rating = carta.valoracion || jugador.media || 0;
  const stats = getPlayerStats(jugador);

  return (
    <article className={`visual-fut-card ${getCardTier(rating)} ${getCardTheme(carta)} ${compact ? 'compact' : ''}`}>
      <div className="visual-card-top">
        <div>
          <strong>{rating}</strong>
          <span>{jugador.posicion || 'FUT'}</span>
        </div>
        <small>{carta.rareza}</small>
      </div>

      <PlayerPortrait player={jugador} className="portrait-frame" />

      <div className="visual-card-name">
        <h3>{jugador.nombre || carta.jugadorNombre}</h3>
        <p>{carta.estiloCarta}</p>
      </div>

      {!compact && (
        <div className="card-stat-grid">
          {stats.map((stat) => (
            <span key={stat.label}>
              <strong>{stat.value}</strong>
              {stat.label}
            </span>
          ))}
        </div>
      )}

      {(onEdit || onDelete) && (
        <div className="row-actions card-actions">
          {onEdit && (
            <button type="button" onClick={() => onEdit(carta)}>
              Editar
            </button>
          )}
          {onDelete && (
            <button className="danger" type="button" onClick={() => onDelete(carta.id)}>
              Borrar
            </button>
          )}
        </div>
      )}
    </article>
  );
}
