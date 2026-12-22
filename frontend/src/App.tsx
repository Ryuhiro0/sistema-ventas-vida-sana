import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import PlantillaApp from './plantillas/PlantillaApp'
import InicioAdmin from './paginas/admin/Inicio'
import PaginaPendiente from './paginas/PaginaPendiente'

function App() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Por ahora "/" lleva al admin; cuando hagamos el login, redirigirá según el rol */}
        <Route path="/" element={<Navigate to="/admin" replace />} />

        {/* Todas las rutas /admin/... usan la plantilla con el menú del administrador */}
        <Route path="/admin" element={<PlantillaApp panel="admin" />}>
          <Route index element={<InicioAdmin />} />
          <Route path="sedes" element={<PaginaPendiente titulo="Sedes" />} />
          <Route path="productos" element={<PaginaPendiente titulo="Productos" />} />
          <Route path="pedidos" element={<PaginaPendiente titulo="Pedidos" />} />
          <Route path="usuarios" element={<PaginaPendiente titulo="Usuarios" />} />
          <Route path="productividad" element={<PaginaPendiente titulo="Productividad" />} />
          <Route path="comisiones" element={<PaginaPendiente titulo="Comisiones" />} />
        </Route>
      </Routes>
    </BrowserRouter>
  )
}

export default App