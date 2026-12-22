// Logo de Vida Sana: la manzana y el nombre
export default function Logo() {
  return (
    <div style={{ display: 'flex', alignItems: 'center', gap: 11 }}>
      <svg width="34" height="34" viewBox="0 0 32 32" aria-hidden="true">
        <path d="M16 10.2c-1.5-1.3-3.6-1.9-5.7-1.5C6.7 9.4 4.6 12.8 5.1 16.8c.7 5.4 4.1 10.2 7.4 10.2 1.3 0 2.1-.7 3.5-.7s2.2.7 3.5.7c3.3 0 6.7-4.8 7.4-10.2.5-4-1.6-7.4-5.2-8.1-2.1-.4-4.2.2-5.7 1.5Z" fill="#7DC242" />
        <path d="M16 10.2c-.2-2.6.6-4.9 2.2-6.6" fill="none" stroke="#14231A" strokeWidth="1.9" strokeLinecap="round" />
        <path d="M18.4 6.3c1.6-2.1 4.2-2.8 6.5-2.2-.5 2.4-2.6 4.2-5.1 4.4-.9.1-1.6-.4-1.4-2.2Z" fill="#4E9A2A" />
        <path d="M10.4 13.3c-1.3.9-1.9 2.5-1.7 4.1" fill="none" stroke="#FFFFFF" strokeOpacity=".7" strokeWidth="1.6" strokeLinecap="round" />
      </svg>
      <span style={{ fontSize: 19, fontWeight: 800, letterSpacing: '-0.025em' }}>
        Vida <span style={{ color: 'var(--color-marca-texto)' }}>Sana</span>
      </span>
    </div>
  )
}