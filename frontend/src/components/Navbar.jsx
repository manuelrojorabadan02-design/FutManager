export default function Navbar({ activeView, onChangeView }) {
  const items = [
    { id: 'dashboard', label: 'Dashboard' },
    { id: 'jugadores', label: 'Jugadores' },
    { id: 'equipos', label: 'Equipos' },
    { id: 'alineaciones', label: 'Alineaciones' },
    { id: 'cartas', label: 'Cartas FUT' },
    { id: 'tests', label: 'JUnit' },
  ];

  return (
    <nav className="navbar" aria-label="Navegacion principal">
      <strong>FutManager</strong>
      <div className="nav-tabs" role="tablist">
        {items.map((item) => (
          <button
            key={item.id}
            className={activeView === item.id ? 'active' : ''}
            onClick={() => onChangeView(item.id)}
            type="button"
          >
            {item.label}
          </button>
        ))}
      </div>
    </nav>
  );
}
