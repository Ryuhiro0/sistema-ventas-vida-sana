import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import ProveedorSesion from './sesion/ProveedorSesion'
import RutaProtegida from './sesion/RutaProtegida'
import PlantillaApp from './plantillas/PlantillaApp'
import InicioSesion from './paginas/InicioSesion'
import InicioAdmin from './paginas/admin/Inicio'
import PaginaPendiente from './paginas/PaginaPendiente'

function App() {
  return (
    <ProveedorSesion>
      <BrowserRouter>
        <Routes>
          <Route path="/login" element={<InicioSesion />} />
          <Route path="/" element={<Navigate to="/login" replace />} />

          {/* Panel del administrador: solo rol ADMIN */}
          <Route path="/admin" element={<RutaProtegida roles={['ADMIN']}><PlantillaApp panel="admin" /></RutaProtegida>}>
            <Route index element={<InicioAdmin />} />
            <Route path="sedes" element={<PaginaPendiente titulo="Sedes" />} />
            <Route path="productos" element={<PaginaPendiente titulo="Productos" />} />
            <Route path="pedidos" element={<PaginaPendiente titulo="Pedidos" />} />
            <Route path="usuarios" element={<PaginaPendiente titulo="Usuarios" />} />
            <Route path="productividad" element={<PaginaPendiente titulo="Productividad" />} />
            <Route path="comisiones" element={<PaginaPendiente titulo="Comisiones" />} />
          </Route>

          {/* Panel del supervisor: solo rol SUPERVISOR */}
          <Route path="/sede" element={<RutaProtegida roles={['SUPERVISOR']}><PlantillaApp panel="supervisor" /></RutaProtegida>}>
            <Route index element={<PaginaPendiente titulo="Inicio de la sede" />} />
            <Route path="*" element={<PaginaPendiente titulo="En construcción" />} />
          </Route>

          {/* Panel de secretaría: solo rol SECRETARIO */}
          <Route path="/secretaria" element={<RutaProtegida roles={['SECRETARIO']}><PlantillaApp panel="secretario" /></RutaProtegida>}>
            <Route index element={<PaginaPendiente titulo="Inicio" />} />
            <Route path="*" element={<PaginaPendiente titulo="En construcción" />} />
          </Route>

          {/* Cualquier dirección que no exista → login */}
          <Route path="*" element={<Navigate to="/login" replace />} />
        </Routes>
      </BrowserRouter>
    </ProveedorSesion>
  )
}

export default App