import { useState } from 'react';
import { PAISES, POSICIONES, withCurrentOption } from '../constants/options.js';
import PlayerPortrait from './PlayerPortrait.jsx';

const numericFields = ['media', 'ritmo', 'tiro', 'pase', 'regate', 'defensa', 'fisico'];
const profileNumberFields = [
  { name: 'edad', label: 'Edad', min: 15, max: 50 },
  { name: 'alturaCm', label: 'Altura cm', min: 140, max: 230 },
  { name: 'dorsal', label: 'Dorsal', min: 1, max: 99 },
];
const imageTypes = ['image/jpeg', 'image/png', 'image/webp'];

export default function PlayerForm({ value, equipos, editingId, onChange, onSubmit, onCancel }) {
  const [imageNotice, setImageNotice] = useState('');

  const update = (event) => {
    const { name, value: nextValue, type } = event.target;
    onChange({
      ...value,
      [name]: type === 'number' ? (nextValue === '' ? '' : Number(nextValue)) : nextValue,
    });
  };

  const updatePhotoFile = (event) => {
    const file = event.target.files?.[0];
    if (!file) {
      return;
    }

    if (!imageTypes.includes(file.type)) {
      setImageNotice('Formato no valido');
      return;
    }

    setImageNotice(file.size > 2 * 1024 * 1024 ? 'Imagen grande, mejor usar menos de 2 MB' : 'Imagen lista');
    const reader = new FileReader();
    reader.onload = () => onChange({ ...value, fotoUrl: reader.result });
    reader.readAsDataURL(file);
  };

  const clearPhoto = () => {
    setImageNotice('');
    onChange({ ...value, fotoUrl: '' });
  };

  return (
    <form className="tool-panel" onSubmit={onSubmit}>
      <div className="section-heading">
        <h2>{editingId ? 'Editar jugador' : 'Crear jugador'}</h2>
      </div>

      <label>
        Nombre
        <input name="nombre" value={value.nombre} onChange={update} required />
      </label>

      <label>
        Posicion
        <select name="posicion" value={value.posicion} onChange={update} required>
          {withCurrentOption(POSICIONES, value.posicion).map((posicion) => (
            <option key={posicion.value} value={posicion.value}>
              {posicion.label}
            </option>
          ))}
        </select>
      </label>

      <div className="form-grid">
        {numericFields.map((field) => (
          <label key={field}>
            {field.toUpperCase()}
            <input
              min="1"
              max="99"
              name={field}
              type="number"
              value={value[field]}
              onChange={update}
              required
            />
          </label>
        ))}
      </div>

      <div className="form-grid">
        {profileNumberFields.map((field) => (
          <label key={field.name}>
            {field.label}
            <input
              min={field.min}
              max={field.max}
              name={field.name}
              type="number"
              value={value[field.name]}
              onChange={update}
            />
          </label>
        ))}
      </div>

      <div className="form-grid">
        <label>
          Nacionalidad
          <select name="nacionalidad" value={value.nacionalidad} onChange={update}>
            <option value="">Sin definir</option>
            {withCurrentOption(PAISES, value.nacionalidad).map((pais) => (
              <option key={pais.value} value={pais.value}>
                {pais.label}
              </option>
            ))}
          </select>
        </label>
        <label>
          Pie
          <select name="pieDominante" value={value.pieDominante} onChange={update}>
            <option value="Derecho">Derecho</option>
            <option value="Izquierdo">Izquierdo</option>
            <option value="Ambidiestro">Ambidiestro</option>
          </select>
        </label>
      </div>

      <div className="photo-editor">
        <PlayerPortrait player={value} className="player-photo form-photo-preview" />
        <div>
          <label>
            Foto URL
            <input name="fotoUrl" value={value.fotoUrl} onChange={update} placeholder="https://..." />
          </label>
          <label>
            Archivo
            <input type="file" accept="image/jpeg,image/png,image/webp" onChange={updatePhotoFile} />
          </label>
          <div className="photo-actions">
            <small>JPG, PNG o WEBP · 2 MB recomendado</small>
            {value.fotoUrl && (
              <button type="button" className="secondary" onClick={clearPhoto}>
                Quitar foto
              </button>
            )}
          </div>
          {imageNotice && <small className="form-note">{imageNotice}</small>}
        </div>
      </div>

      <label>
        Equipo
        <select name="equipoId" value={value.equipoId} onChange={update} required>
          <option value="">Selecciona equipo</option>
          {equipos.map((equipo) => (
            <option key={equipo.id} value={equipo.id}>
              {equipo.nombre}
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
