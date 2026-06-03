import {
  COLORES_CARTA,
  ESTILOS_CARTA,
  RAREZAS_CARTA,
  withCurrentOption,
} from '../constants/options.js';

export default function CardFutForm({ value, jugadores, editingId, onChange, onSubmit, onCancel }) {
  const update = (event) => {
    const { name, value: nextValue, type } = event.target;
    onChange({
      ...value,
      [name]: type === 'number' ? Number(nextValue) : nextValue,
    });
  };

  return (
    <form className="tool-panel" onSubmit={onSubmit}>
      <div className="section-heading">
        <h2>{editingId ? 'Editar carta' : 'Crear carta FUT'}</h2>
      </div>

      <label>
        Rareza
        <select name="rareza" value={value.rareza} onChange={update} required>
          {withCurrentOption(RAREZAS_CARTA, value.rareza).map((rareza) => (
            <option key={rareza.value} value={rareza.value}>
              {rareza.label}
            </option>
          ))}
        </select>
      </label>
      <label>
        Color visual
        <select name="colorVisual" value={value.colorVisual} onChange={update} required>
          {withCurrentOption(COLORES_CARTA, value.colorVisual).map((color) => (
            <option key={color.value} value={color.value}>
              {color.label}
            </option>
          ))}
        </select>
      </label>
      <label>
        Valoracion
        <input name="valoracion" type="number" min="1" max="99" value={value.valoracion} onChange={update} required />
      </label>
      <label>
        Estilo
        <select name="estiloCarta" value={value.estiloCarta} onChange={update} required>
          {withCurrentOption(ESTILOS_CARTA, value.estiloCarta).map((estilo) => (
            <option key={estilo.value} value={estilo.value}>
              {estilo.label}
            </option>
          ))}
        </select>
      </label>
      <label>
        Jugador
        <select name="jugadorId" value={value.jugadorId} onChange={update} required>
          <option value="">Selecciona jugador</option>
          {jugadores.map((jugador) => (
            <option key={jugador.id} value={jugador.id}>
              {jugador.nombre}
            </option>
          ))}
        </select>
      </label>

      <div className="form-actions">
        <button type="submit">Guardar</button>
        {editingId && (
          <button type="button" className="secondary" onClick={onCancel}>
            Cancelar
          </button>
        )}
      </div>
    </form>
  );
}
