import { createContext, useContext } from 'react'
import type { Sesion } from './almacen'

// El "contexto" comparte la sesión con cualquier componente, sin pasarla de uno en uno
export type ValorSesion = {
  sesion: Sesion | null
  entrar: (email: string, clave: string) => Promise<Sesion>
  salir: () => void
}

export const ContextoSesion = createContext<ValorSesion | null>(null)

export function usarSesion() {
  const valor = useContext(ContextoSesion)
  if (!valor) throw new Error('usarSesion debe usarse dentro de <ProveedorSesion>')
  return valor
}