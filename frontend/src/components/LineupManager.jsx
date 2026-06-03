import { useEffect, useMemo, useState } from 'react';
import FutCard from './FutCard.jsx';
import PlayerPortrait from './PlayerPortrait.jsx';
import { findCardForPlayer } from '../utils/playerVisuals.js';

const formations = {
  '4-3-3': [
    slot('POR', 'POR', 50, 88),
    slot('LI', 'LI', 18, 70),
    slot('DFC-1', 'DFC', 38, 72),
    slot('DFC-2', 'DFC', 62, 72),
    slot('LD', 'LD', 82, 70),
    slot('MC-1', 'MC', 30, 52),
    slot('MC-2', 'MC', 50, 48),
    slot('MC-3', 'MC', 70, 52),
    slot('EI', 'EI', 22, 25),
    slot('DC', 'DC', 50, 20),
    slot('ED', 'ED', 78, 25),
  ],
  '4-4-2': [
    slot('POR', 'POR', 50, 88),
    slot('LI', 'LI', 18, 70),
    slot('DFC-1', 'DFC', 38, 72),
    slot('DFC-2', 'DFC', 62, 72),
    slot('LD', 'LD', 82, 70),
    slot('MI', 'EI', 18, 48),
    slot('MC-1', 'MC', 38, 50),
    slot('MC-2', 'MC', 62, 50),
    slot('MD', 'ED', 82, 48),
    slot('DC-1', 'DC', 40, 22),
    slot('DC-2', 'DC', 60, 22),
  ],
  '4-2-3-1': [
    slot('POR', 'POR', 50, 88),
    slot('LI', 'LI', 18, 70),
    slot('DFC-1', 'DFC', 38, 72),
    slot('DFC-2', 'DFC', 62, 72),
    slot('LD', 'LD', 82, 70),
    slot('MCD-1', 'MCD', 38, 56),
    slot('MCD-2', 'MCD', 62, 56),
    slot('MCO', 'MCO', 50, 38),
    slot('EI', 'EI', 22, 34),
    slot('ED', 'ED', 78, 34),
    slot('DC', 'DC', 50, 18),
  ],
  '3-5-2': [
    slot('POR', 'POR', 50, 88),
    slot('DFC-1', 'DFC', 28, 72),
    slot('DFC-2', 'DFC', 50, 74),
    slot('DFC-3', 'DFC', 72, 72),
    slot('LI', 'LI', 15, 50),
    slot('MCD', 'MCD', 38, 55),
    slot('MC', 'MC', 50, 46),
    slot('MCO', 'MCO', 62, 55),
    slot('LD', 'LD', 85, 50),
    slot('DC-1', 'DC', 40, 20),
    slot('DC-2', 'DC', 60, 20),
  ],
};

function slot(slotId, posicion, x, y) {
  return { slot: slotId, posicion, x, y, titular: true, jugadorId: '' };
}

function buildSlots(formacion, savedPositions = []) {
  const savedBySlot = new Map(savedPositions.map((position) => [position.slot, position]));
  const usedIds = new Set();

  return (formations[formacion] || formations['4-3-3']).map((base) => {
    const saved = savedBySlot.get(base.slot);
    if (saved?.jugadorId) {
      usedIds.add(saved.jugadorId);
    }

    return {
      ...base,
      jugadorId: saved?.jugadorId || '',
    };
  }).map((base) => {
    if (base.jugadorId) {
      return base;
    }

    const samePosition = savedPositions.find(
      (position) => position.posicion === base.posicion && position.jugadorId && !usedIds.has(position.jugadorId)
    );
    if (!samePosition) {
      return base;
    }

    usedIds.add(samePosition.jugadorId);
    return { ...base, jugadorId: samePosition.jugadorId };
  });
}

function compatibleScore(player, targetPosition) {
  const playerPosition = player.posicion;
  if (playerPosition === targetPosition) return 35;
  if (targetPosition === 'MC' && ['MCD', 'MCO'].includes(playerPosition)) return 22;
  if (targetPosition === 'MCD' && ['MC', 'DFC'].includes(playerPosition)) return 18;
  if (targetPosition === 'MCO' && ['MC', 'EI', 'ED'].includes(playerPosition)) return 18;
  if (targetPosition === 'DFC' && ['LI', 'LD', 'MCD'].includes(playerPosition)) return 14;
  if (targetPosition === 'LI' && ['LD', 'DFC'].includes(playerPosition)) return 12;
  if (targetPosition === 'LD' && ['LI', 'DFC'].includes(playerPosition)) return 12;
  if (targetPosition === 'DC' && ['EI', 'ED', 'MCO'].includes(playerPosition)) return 14;
  if (['EI', 'ED'].includes(targetPosition) && ['DC', 'MCO', 'MC'].includes(playerPosition)) return 12;
  return 0;
}

function createPreviewCard(player, cards) {
  return (
    findCardForPlayer(player, cards) || {
      jugadorId: player.id,
      jugadorNombre: player.nombre,
      rareza: player.media >= 86 ? 'Especial' : 'Oro',
      colorVisual: player.media >= 86 ? 'azul' : 'dorado',
      valoracion: player.media,
      estiloCarta: player.posicion,
    }
  );
}

export default function LineupManager({ equipos, jugadores, cartas, api, onMessage, onReload }) {
  const [selectedEquipoId, setSelectedEquipoId] = useState('');
  const [lineup, setLineup] = useState(null);
  const [formation, setFormation] = useState('4-3-3');
  const [slots, setSlots] = useState(buildSlots('4-3-3'));
  const [selectedPlayerId, setSelectedPlayerId] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    if (!selectedEquipoId && equipos[0]?.id) {
      setSelectedEquipoId(String(equipos[0].id));
    }
  }, [equipos, selectedEquipoId]);

  const selectedEquipo = useMemo(
    () => equipos.find((equipo) => String(equipo.id) === String(selectedEquipoId)),
    [equipos, selectedEquipoId]
  );

  const teamPlayers = useMemo(
    () =>
      jugadores
        .filter((jugador) => String(jugador.equipoId) === String(selectedEquipoId))
        .sort((a, b) => Number(b.media || 0) - Number(a.media || 0)),
    [jugadores, selectedEquipoId]
  );

  useEffect(() => {
    if (!selectedEquipoId) {
      return;
    }

    let active = true;
    setLoading(true);
    api
      .getAlineacionEquipo(selectedEquipoId)
      .then((data) => {
        if (!active) {
          return;
        }
        const nextFormation = data?.formacion || selectedEquipo?.formacionRecomendada || '4-3-3';
        setLineup(data);
        setFormation(nextFormation);
        setSlots(buildSlots(nextFormation, data?.posiciones || []));
        setSelectedPlayerId(data?.posiciones?.[0]?.jugadorId || teamPlayers[0]?.id || '');
      })
      .catch((exception) => onMessage(exception.message))
      .finally(() => active && setLoading(false));

    return () => {
      active = false;
    };
  }, [api, onMessage, selectedEquipoId, selectedEquipo?.formacionRecomendada, teamPlayers]);

  const playerById = useMemo(
    () => new Map(teamPlayers.map((player) => [Number(player.id), player])),
    [teamPlayers]
  );

  const assignedIds = useMemo(
    () => new Set(slots.filter((lineupSlot) => lineupSlot.jugadorId).map((lineupSlot) => Number(lineupSlot.jugadorId))),
    [slots]
  );

  const benchPlayers = teamPlayers.filter((player) => !assignedIds.has(Number(player.id)));
  const selectedPlayer = playerById.get(Number(selectedPlayerId)) || teamPlayers[0];
  const selectedCard = selectedPlayer ? createPreviewCard(selectedPlayer, cartas) : null;
  const filledSlots = slots.filter((lineupSlot) => lineupSlot.jugadorId).length;

  const changeFormation = (event) => {
    const nextFormation = event.target.value;
    setFormation(nextFormation);
    setSlots((current) => buildSlots(nextFormation, current.filter((lineupSlot) => lineupSlot.jugadorId)));
  };

  const dragPlayer = (event, playerId, fromSlot = '') => {
    const payload = JSON.stringify({ playerId, fromSlot });
    event.dataTransfer.effectAllowed = 'move';
    event.dataTransfer.setData('application/json', payload);
    event.dataTransfer.setData('text/plain', payload);
  };

  const readDragPayload = (event) => {
    const rawPayload = event.dataTransfer.getData('application/json') || event.dataTransfer.getData('text/plain');
    try {
      return JSON.parse(rawPayload);
    } catch {
      return null;
    }
  };

  const dropOnSlot = (event, targetSlot) => {
    event.preventDefault();
    const payload = readDragPayload(event);
    if (!payload?.playerId) {
      return;
    }

    const playerId = Number(payload.playerId);
    setSelectedPlayerId(playerId);
    setSlots((current) => {
      const target = current.find((lineupSlot) => lineupSlot.slot === targetSlot);
      const displacedPlayerId = target?.jugadorId ? Number(target.jugadorId) : '';

      return current.map((lineupSlot) => {
        if (lineupSlot.slot === targetSlot) {
          return { ...lineupSlot, jugadorId: playerId };
        }
        if (payload.fromSlot && lineupSlot.slot === payload.fromSlot) {
          return { ...lineupSlot, jugadorId: displacedPlayerId || '' };
        }
        if (Number(lineupSlot.jugadorId) === playerId) {
          return { ...lineupSlot, jugadorId: '' };
        }
        return lineupSlot;
      });
    });
  };

  const dropToBench = (event) => {
    event.preventDefault();
    const payload = readDragPayload(event);
    if (!payload?.playerId) {
      return;
    }
    setSlots((current) =>
      current.map((lineupSlot) =>
        Number(lineupSlot.jugadorId) === Number(payload.playerId) ? { ...lineupSlot, jugadorId: '' } : lineupSlot
      )
    );
  };

  const assignToBestEmptySlot = (player) => {
    setSelectedPlayerId(player.id);
    setSlots((current) => {
      const candidate = current
        .filter((lineupSlot) => !lineupSlot.jugadorId)
        .sort((a, b) => compatibleScore(player, b.posicion) - compatibleScore(player, a.posicion))[0];
      if (!candidate) {
        return current;
      }
      return current.map((lineupSlot) =>
        lineupSlot.slot === candidate.slot ? { ...lineupSlot, jugadorId: player.id } : lineupSlot
      );
    });
  };

  const autoFill = () => {
    const used = new Set();
    setSlots((current) =>
      current.map((lineupSlot) => {
        const candidate = teamPlayers
          .filter((player) => !used.has(player.id))
          .sort(
            (a, b) =>
              Number(b.media || 0) + compatibleScore(b, lineupSlot.posicion) -
              (Number(a.media || 0) + compatibleScore(a, lineupSlot.posicion))
          )[0];

        if (!candidate) {
          return { ...lineupSlot, jugadorId: '' };
        }

        used.add(candidate.id);
        return { ...lineupSlot, jugadorId: candidate.id };
      })
    );
    setSelectedPlayerId(teamPlayers[0]?.id || '');
  };

  const clearLineup = () => {
    setSlots(buildSlots(formation));
    setSelectedPlayerId(teamPlayers[0]?.id || '');
  };

  const saveLineup = async () => {
    if (!selectedEquipoId) {
      onMessage('Selecciona un equipo');
      return;
    }

    const payload = {
      equipoId: Number(selectedEquipoId),
      nombre: lineup?.nombre || `Once ${selectedEquipo?.nombre || 'FutManager'}`,
      formacion: formation,
      posiciones: slots
        .filter((lineupSlot) => lineupSlot.jugadorId)
        .map((lineupSlot) => ({
          jugadorId: Number(lineupSlot.jugadorId),
          slot: lineupSlot.slot,
          posicion: lineupSlot.posicion,
          x: lineupSlot.x,
          y: lineupSlot.y,
          titular: true,
        })),
    };

    try {
      const saved = lineup?.id
        ? await api.updateAlineacion(lineup.id, payload)
        : await api.createAlineacion(payload);
      setLineup(saved);
      setFormation(saved.formacion);
      setSlots(buildSlots(saved.formacion, saved.posiciones));
      onMessage(`Alineacion guardada: ${saved.equipoNombre}`);
      await onReload();
    } catch (exception) {
      onMessage(exception.message);
    }
  };

  const removeLineup = async () => {
    if (!lineup?.id) {
      clearLineup();
      return;
    }

    try {
      await api.deleteAlineacion(lineup.id);
      setLineup(null);
      clearLineup();
      onMessage('Alineacion eliminada');
    } catch (exception) {
      onMessage(exception.message);
    }
  };

  return (
    <section className="lineup-page">
      <div className="lineup-toolbar">
        <div className="section-heading">
          <h2>Gestor de alineaciones</h2>
          <span>{filledSlots}/11 titulares</span>
        </div>
        <div className="lineup-controls">
          <label>
            Equipo
            <select value={selectedEquipoId} onChange={(event) => setSelectedEquipoId(event.target.value)}>
              {equipos.map((equipo) => (
                <option key={equipo.id} value={equipo.id}>
                  {equipo.nombre}
                </option>
              ))}
            </select>
          </label>
          <label>
            Formacion
            <select value={formation} onChange={changeFormation}>
              {Object.keys(formations).map((option) => (
                <option key={option} value={option}>
                  {option}
                </option>
              ))}
            </select>
          </label>
          <button type="button" onClick={autoFill} disabled={!teamPlayers.length}>
            Auto once
          </button>
          <button type="button" className="secondary" onClick={clearLineup}>
            Limpiar
          </button>
          <button type="button" onClick={saveLineup} disabled={!selectedEquipoId || loading}>
            Guardar
          </button>
          <button type="button" className="danger" onClick={removeLineup}>
            Borrar
          </button>
        </div>
      </div>

      <div className="lineup-layout">
        <div className="pitch-wrap">
          {loading && <div className="skeleton-line" />}
          <div className="pitch" aria-label="Campo de alineacion">
            <div className="pitch-center" aria-hidden="true" />
            <div className="pitch-box top" aria-hidden="true" />
            <div className="pitch-box bottom" aria-hidden="true" />
            {slots.map((lineupSlot) => {
              const player = playerById.get(Number(lineupSlot.jugadorId));
              return (
                <button
                  type="button"
                  key={lineupSlot.slot}
                  className={`lineup-slot ${player ? 'filled' : ''}`}
                  style={{ left: `${lineupSlot.x}%`, top: `${lineupSlot.y}%` }}
                  onDragOver={(event) => event.preventDefault()}
                  onDrop={(event) => dropOnSlot(event, lineupSlot.slot)}
                  onClick={() => player && setSelectedPlayerId(player.id)}
                  draggable={Boolean(player)}
                  onDragStart={(event) => player && dragPlayer(event, player.id, lineupSlot.slot)}
                >
                  {player ? (
                    <>
                      <PlayerPortrait player={player} className="lineup-face" />
                      <strong>{player.media}</strong>
                      <span>{player.nombre}</span>
                    </>
                  ) : (
                    <>
                      <strong>{lineupSlot.posicion}</strong>
                      <span>{lineupSlot.slot}</span>
                    </>
                  )}
                </button>
              );
            })}
          </div>
        </div>

        <aside className="lineup-side">
          <div className="selected-player">
            <div className="section-heading">
              <h2>Jugador activo</h2>
              <span>{selectedPlayer?.posicion || '--'}</span>
            </div>
            {selectedCard ? (
              <FutCard carta={selectedCard} jugadores={teamPlayers} compact />
            ) : (
              <div className="empty-panel">Sin jugador seleccionado</div>
            )}
          </div>

          <div className="bench-panel" onDragOver={(event) => event.preventDefault()} onDrop={dropToBench}>
            <div className="section-heading">
              <h2>Banquillo</h2>
              <span>{benchPlayers.length}</span>
            </div>
            <div className="bench-list">
              {benchPlayers.map((player) => (
                <article
                  key={player.id}
                  className="bench-player"
                  draggable
                  onDragStart={(event) => dragPlayer(event, player.id)}
                  onClick={() => setSelectedPlayerId(player.id)}
                >
                  <PlayerPortrait player={player} className="bench-face" />
                  <div>
                    <strong>{player.nombre}</strong>
                    <span>{player.posicion} | {player.media} MED</span>
                  </div>
                  <button type="button" className="secondary" onClick={() => assignToBestEmptySlot(player)}>
                    Titular
                  </button>
                </article>
              ))}
              {!benchPlayers.length && <div className="empty-panel">Todos los jugadores disponibles estan en el once</div>}
            </div>
          </div>
        </aside>
      </div>
    </section>
  );
}
