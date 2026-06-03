import { LIGAS, PAISES, withCurrentOption } from '../constants/options.js';

const formaciones = ['4-3-3', '4-4-2', '4-2-3-1', '3-5-2'];
const statFields = [
  { name: 'partidosJugados', label: 'PJ' },
  { name: 'victorias', label: 'V' },
  { name: 'empates', label: 'E' },
  { name: 'derrotas', label: 'D' },
  { name: 'golesFavor', label: 'GF' },
  { name: 'golesContra', label: 'GC' },
  { name: 'puntos', label: 'PTS' },
  { name: 'valoracionMedia', label: 'Media' },
];

export default function TeamForm({ value, editingId, onChange, onSubmit, onCancel }) {
  const update = (event) => {
    onChange({ ...value, [event.target.name]: event.target.value });
  };

  return (
    <form className="tool-panel" onSubmit={onSubmit}>
      <div className="section-heading">
        <h2>{editingId ? 'Editar equipo' : 'Crear equipo'}</h2>
      </div>

      <label>
        Nombre
        <input name="nombre" value={value.nombre} onChange={update} required />
      </label>
      <label>
        Liga
        <select name="liga" value={value.liga} onChange={update} required>
          {withCurrentOption(LIGAS, value.liga).map((liga) => (
            <option key={liga.value} value={liga.value}>
              {liga.label}
            </option>
          ))}
        </select>
      </label>
      <label>
        Pais
        <select name="pais" value={value.pais} onChange={update} required>
          {withCurrentOption(PAISES, value.pais).map((pais) => (
            <option key={pais.value} value={pais.value}>
              {pais.label}
            </option>
          ))}
        </select>
      </label>
      <label>
        Estadio
        <input name="estadio" value={value.estadio} onChange={update} />
      </label>
      <label>
        Imagen URL
        <input name="imagenUrl" value={value.imagenUrl} onChange={update} placeholder="https://..." />
      </label>
      <label>
        Formacion recomendada
        <select name="formacionRecomendada" value={value.formacionRecomendada} onChange={update}>
          {formaciones.map((formacion) => (
            <option key={formacion} value={formacion}>
              {formacion}
            </option>
          ))}
        </select>
      </label>

      <div className="form-grid compact-fields">
        {statFields.map((field) => (
          <label key={field.name}>
            {field.label}
            <input
              min="0"
              max={field.name === 'valoracionMedia' ? '99' : undefined}
              name={field.name}
              type="number"
              value={value[field.name]}
              onChange={update}
            />
          </label>
        ))}
      </div>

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
