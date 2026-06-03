const portraitByName = {
  'Alex Vega': 'portrait-a',
  'Mario Cruz': 'portrait-b',
  'Nico Soler': 'portrait-c',
  'Dani Torres': 'portrait-d',
};

const portraitClasses = ['portrait-a', 'portrait-b', 'portrait-c', 'portrait-d'];

const statLabels = [
  { key: 'ritmo', label: 'RIT' },
  { key: 'tiro', label: 'TIR' },
  { key: 'pase', label: 'PAS' },
  { key: 'regate', label: 'REG' },
  { key: 'defensa', label: 'DEF' },
  { key: 'fisico', label: 'FIS' },
];

function hashText(text) {
  return String(text || '')
    .split('')
    .reduce((total, character) => total + character.charCodeAt(0), 0);
}

export function getPortraitClass(player = {}) {
  if (portraitByName[player.nombre]) {
    return portraitByName[player.nombre];
  }

  const seed = player.id || hashText(player.nombre);
  return portraitClasses[Math.abs(seed) % portraitClasses.length];
}

export function getCardTier(media = 0) {
  if (media >= 90) return 'elite';
  if (media >= 80) return 'gold';
  if (media >= 70) return 'silver';
  return 'bronze';
}

export function getCardTheme(carta = {}) {
  const source = `${carta.colorVisual || carta.rareza || ''}`.toLowerCase();

  if (source.includes('azul')) return 'theme-blue';
  if (source.includes('verde')) return 'theme-green';
  if (source.includes('rojo')) return 'theme-red';
  if (source.includes('plate')) return 'theme-silver';
  if (source.includes('bronce')) return 'theme-bronze';
  return 'theme-gold';
}

export function getPlayerStats(player = {}) {
  return statLabels.map((stat) => ({
    label: stat.label,
    value: player[stat.key] ?? '--',
  }));
}

export function getTopStat(player = {}) {
  return getPlayerStats(player)
    .filter((stat) => Number.isFinite(Number(stat.value)))
    .sort((a, b) => Number(b.value) - Number(a.value))[0];
}

export function averageRating(players = []) {
  if (!players.length) {
    return 0;
  }

  const total = players.reduce((sum, player) => sum + Number(player.media || 0), 0);
  return Math.round(total / players.length);
}

export function findPlayerForCard(carta, players = []) {
  return (
    players.find((player) => player.id === carta.jugadorId) ||
    players.find((player) => player.nombre === carta.jugadorNombre) ||
    {
      id: carta.jugadorId,
      nombre: carta.jugadorNombre,
      media: carta.valoracion,
    }
  );
}

export function findCardForPlayer(player, cards = []) {
  return (
    cards
      .filter((card) => card.jugadorId === player.id || card.jugadorNombre === player.nombre)
      .sort((a, b) => Number(b.valoracion || 0) - Number(a.valoracion || 0))[0] || null
  );
}
