import axios from 'axios'
import { leerSesionGuardada, borrarSesionGuardada } from '../sesion/almacen'

// Todas las peticiones van a /api (el proxy de Vite las manda a Spring Boot)
export const cliente = axios.create({ baseURL: '/api' })

// Antes de cada petición: agrega el token, si hay sesión
cliente.interceptors.request.use((config) => {
  const sesion = leerSesionGuardada()
  if (sesion) config.headers.Authorization = `Bearer ${sesion.token}`
  return config
})

// Si el backend responde 401 (token vencido o inválido): cierra la sesión y manda al login
cliente.interceptors.response.use(
  (respuesta) => respuesta,
  (error) => {
    const esLogin = error.config?.url?.includes('/auth/login')
    if (error.response?.status === 401 && !esLogin) {
      borrarSesionGuardada()
      window.location.href = '/login'
    }
    return Promise.reject(error)
  },
)

// Saca el "mensaje" de tu ErrorRespuesta de Spring Boot
export function mensajeDeError(error: unknown, porDefecto = 'Ocurrió un error. Intenta de nuevo.') {
  if (axios.isAxiosError(error)) return error.response?.data?.mensaje ?? porDefecto
  return porDefecto
}

export function erroresDeCampos(error: unknown): Record<string, string> {
  if (axios.isAxiosError(error)) return error.response?.data?.errores ?? {}
  return {}
}