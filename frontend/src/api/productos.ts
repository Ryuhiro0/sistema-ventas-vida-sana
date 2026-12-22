import { cliente } from './cliente'

// Igual a tu ProductoResponse de Java
export type Producto = {
  id: number
  nombre: string
  fotoUrl: string | null
  activo: boolean
}

// Igual a tu ProductoRequest de Java
export type DatosProducto = {
  nombre: string
  fotoUrl: string | null
}

export async function listarProductos() {
  const { data } = await cliente.get<Producto[]>('/productos')
  return data
}

export async function crearProducto(datos: DatosProducto) {
  const { data } = await cliente.post<Producto>('/productos', datos)
  return data
}

export async function actualizarProducto(id: number, datos: DatosProducto) {
  const { data } = await cliente.put<Producto>(`/productos/${id}`, datos)
  return data
}

export async function desactivarProducto(id: number) {
  await cliente.patch(`/productos/${id}/desactivar`)
}

export async function eliminarProducto(id: number) {
  await cliente.delete(`/productos/${id}`)
}

export async function activarProducto(id: number) {
  await cliente.patch(`/productos/${id}/activar`)
}