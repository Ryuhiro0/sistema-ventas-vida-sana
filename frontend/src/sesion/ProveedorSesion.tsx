import { useState, type ReactNode } from 'react'
import { ContextoSesion } from './contexto'
import { guardarSesion, leerSesionGuardada, borrarSesionGuardada, type Sesion } from './almacen'
import { iniciarSesion } from '../api/autenticacion'

export default function ProveedorSesion({ children }: { children: ReactNode }) {
  // Al abrir la app, recupera la sesión guardada si no ha vencido
  const [sesion, setSesion] = useState<Sesion | null>(leerSesionGuardada)

  async function entrar(email: string, clave: string) {
    const r = await iniciarSesion(email, clave)
    const nueva: Sesion = {
      token: r.token,
      expiraEn: Date.now() + r.expiraEnSegundos * 1000,
      usuarioId: r.usuarioId,
      nombre: r.nombre,
      rol: r.rol,
      sedeId: r.sedeId,
    }
    guardarSesion(nueva)
    setSesion(nueva)
    return nueva
  }

  function salir() {
    borrarSesionGuardada()
    setSesion(null)
  }

  return <ContextoSesion.Provider value={{ sesion, entrar, salir }}>{children}</ContextoSesion.Provider>
}