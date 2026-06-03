import FutCard from './FutCard.jsx';

export default function CardFutList({ cartas, jugadores, onEdit, onDelete }) {
  return (
    <section className="content-area">
      <div className="section-heading">
        <h2>Cartas generadas</h2>
        <span>{cartas.length} cartas</span>
      </div>

      <div className="card-showcase-grid">
        {cartas.map((carta) => (
          <FutCard
            key={carta.id}
            carta={carta}
            jugadores={jugadores}
            onEdit={onEdit}
            onDelete={onDelete}
          />
        ))}
      </div>
    </section>
  );
}
