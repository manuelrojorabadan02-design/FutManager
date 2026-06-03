export default function TeamList({ equipos, onEdit, onDelete }) {
  return (
    <section className="content-area">
      <div className="section-heading">
        <h2>Equipos</h2>
        <span>{equipos.length} registros</span>
      </div>

      <div className="table-list">
        {equipos.map((equipo) => (
          <article className="list-row" key={equipo.id}>
            <div>
              <strong>{equipo.nombre}</strong>
              <span>{equipo.liga} | {equipo.pais} | {equipo.formacionRecomendada || 'Sin formacion'}</span>
            </div>
            <small>
              {equipo.estadio || 'Sin estadio'} | {equipo.totalJugadores} jugadores | {equipo.puntos ?? 0} pts
            </small>
            <div className="team-mini-stats">
              <span>{equipo.victorias ?? 0}V</span>
              <span>{equipo.empates ?? 0}E</span>
              <span>{equipo.derrotas ?? 0}D</span>
              <span>{equipo.valoracionMedia ?? '--'} MED</span>
            </div>
            <div className="row-actions">
              <button type="button" onClick={() => onEdit(equipo)}>
                Editar
              </button>
              <button className="danger" type="button" onClick={() => onDelete(equipo.id)}>
                Borrar
              </button>
            </div>
          </article>
        ))}
      </div>
    </section>
  );
}
