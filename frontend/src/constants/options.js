export const POSICIONES = [
  { value: 'POR', label: 'Portero (POR)' },
  { value: 'LD', label: 'Lateral derecho (LD)' },
  { value: 'DFC', label: 'Defensa central (DFC)' },
  { value: 'LI', label: 'Lateral izquierdo (LI)' },
  { value: 'MCD', label: 'Mediocentro defensivo (MCD)' },
  { value: 'MC', label: 'Mediocentro (MC)' },
  { value: 'MCO', label: 'Mediocentro ofensivo (MCO)' },
  { value: 'ED', label: 'Extremo derecho (ED)' },
  { value: 'EI', label: 'Extremo izquierdo (EI)' },
  { value: 'DC', label: 'Delantero centro (DC)' },
];

export const LIGAS = [
  { value: 'LaLiga', label: 'LaLiga' },
  { value: 'Liga Norte', label: 'Liga Norte' },
  { value: 'Liga Sur', label: 'Liga Sur' },
  { value: 'Liga Este', label: 'Liga Este' },
  { value: 'Liga Oeste', label: 'Liga Oeste' },
  { value: 'Liga Test', label: 'Liga Test' },
];

export const PAISES = [
  { value: 'Espana', label: 'Espana' },
  { value: 'Francia', label: 'Francia' },
  { value: 'Italia', label: 'Italia' },
  { value: 'Alemania', label: 'Alemania' },
  { value: 'Portugal', label: 'Portugal' },
  { value: 'Inglaterra', label: 'Inglaterra' },
  { value: 'Brasil', label: 'Brasil' },
  { value: 'Uruguay', label: 'Uruguay' },
  { value: 'Polonia', label: 'Polonia' },
  { value: 'Paises Bajos', label: 'Paises Bajos' },
  { value: 'Belgica', label: 'Belgica' },
  { value: 'Grecia', label: 'Grecia' },
  { value: 'Chile', label: 'Chile' },
  { value: 'Serbia', label: 'Serbia' },
  { value: 'Suiza', label: 'Suiza' },
  { value: 'Nigeria', label: 'Nigeria' },
  { value: 'Marruecos', label: 'Marruecos' },
  { value: 'Colombia', label: 'Colombia' },
];

export const RAREZAS_CARTA = [
  { value: 'Bronce', label: 'Bronce' },
  { value: 'Plata', label: 'Plata' },
  { value: 'Oro', label: 'Oro' },
  { value: 'Especial', label: 'Especial' },
];

export const COLORES_CARTA = [
  { value: 'bronce', label: 'Bronce' },
  { value: 'plateado', label: 'Plateado' },
  { value: 'dorado', label: 'Dorado' },
  { value: 'azul', label: 'Azul' },
  { value: 'verde', label: 'Verde' },
  { value: 'rojo', label: 'Rojo' },
];

export const ESTILOS_CARTA = [
  { value: 'equilibrada', label: 'Equilibrada' },
  { value: 'ofensiva', label: 'Ofensiva' },
  { value: 'defensiva', label: 'Defensiva' },
  { value: 'finalizadora', label: 'Finalizadora' },
  { value: 'creadora', label: 'Creadora' },
];

export function withCurrentOption(options, currentValue) {
  if (!currentValue || options.some((option) => option.value === currentValue)) {
    return options;
  }

  return [{ value: currentValue, label: currentValue }, ...options];
}
