import { NavLink } from 'react-router-dom'
import {
  House, MapPin, Package, Truck, Users, ChartColumn, Percent,
  FileText, Wallet, Boxes, Receipt, Landmark, Upload, LogOut,
} from 'lucide-react'
import type { LucideIcon } from 'lucide-react'
import Logo from './Logo'
import { usarSesion } from '../sesion/contexto'

export type Panel = 'admin' | 'supervisor' | 'secretario'

type ItemMenu = { texto: string; ruta: string; icono: LucideIcon; contador?: number }

// Cada panel tiene su propio menú, según lo que el rol puede hacer
const menus: Record<Panel, ItemMenu[]> = {
  admin: [
    { texto: 'Inicio', ruta: '/admin', icono: House },
    { texto: 'Sedes', ruta: '/admin/sedes', icono: MapPin },
    { texto: 'Productos', ruta: '/admin/productos', icono: Package },
    { texto: 'Pedidos', ruta: '/admin/pedidos', icono: Truck, contador: 3 },
    { texto: 'Usuarios', ruta: '/admin/usuarios', icono: Users },
    { texto: 'Productividad', ruta: '/admin/productividad', icono: ChartColumn },
    { texto: 'Comisiones', ruta: '/admin/comisiones', icono: Percent },
  ],
  supervisor: [
    { texto: 'Inicio', ruta: '/sede', icono: House },
    { texto: 'Contratos', ruta: '/sede/contratos', icono: FileText },
    { texto: 'Cartera', ruta: '/sede/cartera', icono: Wallet, contador: 4 },
    { texto: 'Inventario', ruta: '/sede/inventario', icono: Boxes },
    { texto: 'Empleados', ruta: '/sede/empleados', icono: Users },
    { texto: 'Comisiones', ruta: '/sede/comisiones', icono: Percent },
    { texto: 'Caja', ruta: '/sede/caja', icono: Landmark },
    { texto: 'Gastos', ruta: '/sede/gastos', icono: Receipt },
    { texto: 'Reportes', ruta: '/sede/reportes', icono: ChartColumn },
    { texto: 'Importar Excel', ruta: '/sede/importar', icono: Upload },
  ],
  secretario: [
    { texto: 'Inicio', ruta: '/secretaria', icono: House },
    { texto: 'Contratos', ruta: '/secretaria/contratos', icono: FileText },
    { texto: 'Cartera', ruta: '/secretaria/cartera', icono: Wallet, contador: 4 },
    { texto: 'Gastos', ruta: '/secretaria/gastos', icono: Receipt },
    { texto: 'Inventario', ruta: '/secretaria/inventario', icono: Boxes },
    { texto: 'Empleados', ruta: '/secretaria/empleados', icono: Users },
    { texto: 'Importar Excel', ruta: '/secretaria/importar', icono: Upload },
  ],
}

const nombresRol = { ADMIN: 'Administrador', SUPERVISOR: 'Supervisor', SECRETARIO: 'Secretario' }

export default function BarraLateral({ panel }: { panel: Panel }) {
  const { sesion, salir } = usarSesion()
  const iniciales = (sesion?.nombre ?? '?').split(' ').map((p) => p[0]).join('').slice(0, 2).toUpperCase()

  return (
    <aside className="barra-lateral" aria-label="Menú principal">
      <div className="barra-lateral__logo"><Logo /></div>
      <span className="barra-lateral__seccion">Menú</span>
      <nav style={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
        {menus[panel].map((item) => (
          <NavLink key={item.ruta} to={item.ruta} end className="menu-item">
            <item.icono size={20} strokeWidth={1.9} />
            {item.texto}
            {item.contador && <span className="menu-item__contador">{item.contador}</span>}
          </NavLink>
        ))}
      </nav>
      <div className="barra-lateral__usuario">
        <span className="avatar">{iniciales}</span>
        <span style={{ display: 'flex', flexDirection: 'column', flex: 1, minWidth: 0 }}>
          <strong>{sesion?.nombre}</strong>
          <span style={{ fontSize: 12, color: 'var(--color-texto-suave)' }}>{sesion && nombresRol[sesion.rol]}</span>
        </span>
        <button type="button" onClick={salir} aria-label="Cerrar sesión" title="Cerrar sesión"
          style={{ border: 0, background: 'transparent', cursor: 'pointer', color: 'var(--color-texto-suave)', padding: 6 }}>
          <LogOut size={18} />
        </button>
      </div>
    </aside>
  )
}