import { cliente } from './cliente'
import type { Rol } from '../sesion/almacen'

// Igual a tu LoginResponse de Java
export type RespuestaLogin = {
  token: string
  expiraEnSegundos: number
  usuarioId: number
  nombre: string
  rol: Rol
  sedeId: number | null
}

export async function iniciarSesion(email: string, password: string) {
  const { data } = await cliente.post<RespuestaLogin>('/auth/login', { email, password })
  return data
}