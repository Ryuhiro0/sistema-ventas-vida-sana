function App() {
  return (
    <div style={{ padding: 40, display: 'flex', flexDirection: 'column', gap: 16 }}>
      <h1 style={{ fontSize: 28, fontWeight: 800 }}>
        Vida <span style={{ color: 'var(--color-marca-texto)' }}>Sana</span>
      </h1>
      <p style={{ color: 'var(--color-texto-suave)' }}>Prueba de colores y fuente</p>
      <button style={{
        alignSelf: 'flex-start', height: 42, padding: '0 18px', border: 0,
        borderRadius: 'var(--radio-md)', background: 'var(--color-marca)',
        color: 'var(--color-tinta)', fontFamily: 'inherit', fontWeight: 700,
      }}>
        Ingresar
      </button>
    </div>
  )
}

export default App