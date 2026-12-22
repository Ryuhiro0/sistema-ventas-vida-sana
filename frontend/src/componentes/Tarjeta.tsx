import type { ReactNode } from 'react'

type PropsTarjeta = {
  children: ReactNode   // lo que va dentro de la tarjeta
  oscura?: boolean      // la versión oscura para el dato principal de cada pantalla
  className?: string
}

export default function Tarjeta({ children, oscura = false, className = '' }: PropsTarjeta) {
  return <div className={`tarjeta ${oscura ? 'tarjeta--oscura' : ''} ${className}`}>{children}</div>
}