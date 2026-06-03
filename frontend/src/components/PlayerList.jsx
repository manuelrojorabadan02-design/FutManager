import PlayerCard from './PlayerCard.jsx';
import { POSICIONES } from '../constants/options.js';

export default function PlayerList({ jugadores, equipos, filters, onFiltersChange, onEdit, onDelete }) {
  const updateFilter = (event) => {
    const { name, value } = event.target;
    onFiltersChange({ ...filters, [name]: value });
  };

  return (
    <section className="content-area">
      <div className="section-heading">
        <h2>Jugadores</h2>
        <span>{jugadores.length} registros</span>
      </div>

      <div className="filter-bar">
        <label>
          Posicion
          <select name="posicion" value={filters.posicion} onChange={updateFilter}>
            <option value="">Todas</option>
            {POSICIONES.map((posicion) => (
              <option key={posicion.value} value={posicion.value}>
                {posicion.label}
              </option>
            ))}
          </select>
        </label>
        <label>
          Media minima
          <input name="mediaMin" type="number" min="1" max="99" value={filters.mediaMin} onChange={updateFilter} />
        </label>
        <label>
          Equipo
          <select name="equipoId" value={filters.equipoId} onChange={updateFilter}>
            <option value="">Todos</option>
            {equipos.map((equipo) => (
              <option key={equipo.id} value={equipo.id}>
                {equipo.nombre}
              </option>
            ))}
          </select>
        </label>
      </div>

      <div className="player-grid">
        {jugadores.map((jugador) => (
          <PlayerCard key={jugador.id} jugador={jugador} onEdit={onEdit} onDelete={onDelete} />
        ))}
      </div>
    </section>
  );
}
