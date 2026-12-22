import Tarjeta from './Tarjeta'

type PropsIndicador = {
  etiqueta: string   // ej: "Ventas del mes"
  valor: string      // ej: "$ 47.250.000"
  pie?: string       // texto pequeño de abajo
  oscuro?: boolean
}

export default function Indicador({ etiqueta, valor, pie, oscuro = false }: PropsIndicador) {
  return (
    <Tarjeta oscura={oscuro} className="indicador">
      <span className="indicador__etiqueta">{etiqueta}</span>
      <span className="indicador__valor">{valor}</span>
      {pie && <span className="indicador__pie">{pie}</span>}
    </Tarjeta>
  )
}