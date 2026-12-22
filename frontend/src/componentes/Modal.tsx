import { useEffect, type ReactNode } from 'react'
import { X } from 'lucide-react'

type PropsModal = {
  titulo: string
  abierto: boolean
  alCerrar: () => void
  children: ReactNode
}

// Ventana que aparece encima de la pantalla. Se cierra con la X, con Escape o haciendo clic afuera.
export default function Modal({ titulo, abierto, alCerrar, children }: PropsModal) {
  useEffect(() => {
    if (!abierto) return
    const alPresionar = (e: KeyboardEvent) => { if (e.key === 'Escape') alCerrar() }
    window.addEventListener('keydown', alPresionar)
    return () => window.removeEventListener('keydown', alPresionar)
  }, [abierto, alCerrar])

  if (!abierto) return null

  return (
    <div className="modal__fondo" onClick={alCerrar}>
      <div className="modal" role="dialog" aria-modal="true" aria-labelledby="modal-titulo"
        onClick={(e) => e.stopPropagation()}>
        <div className="modal__cabecera">
          <h2 id="modal-titulo">{titulo}</h2>
          <button type="button" className="modal__cerrar" onClick={alCerrar} aria-label="Cerrar"><X size={18} /></button>
        </div>
        {children}
      </div>
    </div>
  )
}