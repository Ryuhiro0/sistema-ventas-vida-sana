import type { ReactNode } from 'react'
import { Navigate } from 'react-router-dom'
import { usarSesion } from './contexto'
import { rutaInicio } from './rutas'
import type { Rol } from './almacen'

// Sin sesión → al login. Con sesión pero sin el rol permitido → a su propio panel.
export default function RutaProtegida({ roles, children }: { roles: Rol[]; children: ReactNode }) {
  const { sesion } = usarSesion()
  if (!sesion) return <Navigate to="/login" replace />
  if (!roles.includes(sesion.rol)) return <Navigate to={rutaInicio(sesion.rol)} replace />
  return children
}