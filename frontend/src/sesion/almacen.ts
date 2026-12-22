// Guarda la sesión en el navegador (localStorage) para no pedir login cada vez que se recarga la página.
export type Rol = 'ADMIN' | 'SUPERVISOR' | 'SECRETARIO'

export type Sesion = {
  token: string
  expiraEn: number        // fecha en milisegundos en que vence el token
  usuarioId: number
  nombre: string
  rol: Rol
  sedeId: number | null   // el admin no tiene sede
}

const CLAVE = 'vida-sana-sesion'

export function guardarSesion(sesion: Sesion) {
  localStorage.setItem(CLAVE, JSON.stringify(sesion))
}

export function leerSesionGuardada(): Sesion | null {
  const texto = localStorage.getItem(CLAVE)
  if (!texto) return null
  const sesion = JSON.parse(texto) as Sesion
  if (Date.now() > sesion.expiraEn) {   // token vencido: hay que entrar de nuevo
    localStorage.removeItem(CLAVE)
    return null
  }
  return sesion
}

export function borrarSesionGuardada() {
  localStorage.removeItem(CLAVE)
}