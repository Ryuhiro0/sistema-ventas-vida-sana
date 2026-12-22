import type { Rol } from './almacen'

// A dónde va cada rol después de entrar
export function rutaInicio(rol: Rol) {
  if (rol === 'ADMIN') return '/admin'
  if (rol === 'SUPERVISOR') return '/sede'
  return '/secretaria'
}