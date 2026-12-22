import BarraSuperior from '../../componentes/BarraSuperior'
import Boton from '../../componentes/Boton'
import Indicador from '../../componentes/Indicador'

export default function Inicio() {
  return (
    <>
      <BarraSuperior
        miga="Todas las sedes · diciembre 2026"
        titulo="Inicio"
        acciones={<Boton>Exportar Excel</Boton>}
      />
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(220px, 1fr))', gap: 20 }}>
        <Indicador oscuro etiqueta="Ingresos de la quincena" valor="$ 38.640.000" pie="Cartera + contado" />
        <Indicador etiqueta="Productos vendidos" valor="350" pie="3 sedes" />
        <Indicador etiqueta="Cartera por cobrar" valor="$ 96.380.000" pie="Todas las sedes" />
        <Indicador etiqueta="Devoluciones y fugas" valor="14" pie="Esta quincena" />
      </div>
    </>
  )
}