import Boton from './componentes/Boton'
import Etiqueta from './componentes/Etiqueta'
import Indicador from './componentes/Indicador'

function App() {
  return (
    <div style={{ padding: 40, display: 'flex', flexDirection: 'column', gap: 24 }}>
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(3, 1fr)', gap: 20 }}>
        <Indicador oscuro etiqueta="Ventas del mes" valor="$ 47.250.000" pie="350 productos" />
        <Indicador etiqueta="Recaudo" valor="$ 38.640.000" pie="Cartera cobrada" />
        <Indicador etiqueta="Devoluciones" valor="14" pie="9 NR y 5 NRP" />
      </div>
      <div style={{ display: 'flex', gap: 10 }}>
        <Boton variante="principal">+ Nuevo contrato</Boton>
        <Boton variante="oscuro">Guardar</Boton>
        <Boton>Exportar Excel</Boton>
        <Boton variante="peligro" pequeno>Rechazar</Boton>
      </div>
      <div style={{ display: 'flex', gap: 8 }}>
        <Etiqueta tipo="exito" texto="Activo" />
        <Etiqueta tipo="info" texto="Aprobado" />
        <Etiqueta tipo="error" texto="NR" />
        <Etiqueta tipo="aviso" texto="Pendiente" />
        <Etiqueta texto="Cancelado" />
      </div>
    </div>
  )
}

export default App