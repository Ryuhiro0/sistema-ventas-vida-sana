import { Outlet } from 'react-router-dom'
import BarraLateral from '../componentes/BarraLateral'
import type { Panel } from '../componentes/BarraLateral'

// Menú a la izquierda y, a la derecha, la página que toque según la ruta.
// <Outlet /> es el hueco donde React Router pone esa página.
export default function PlantillaApp({ panel }: { panel: Panel }) {
  return (
    <div className="app">
      <BarraLateral panel={panel} />
      <main className="principal">
        <Outlet />
      </main>
    </div>
  )
}