import type { ReactNode } from 'react'

type PropsBarraSuperior = {
  miga: string          // texto pequeño de arriba, ej: "Todas las sedes · diciembre 2026"
  titulo: string
  acciones?: ReactNode  // botones de la derecha
}

export default function BarraSuperior({ miga, titulo, acciones }: PropsBarraSuperior) {
  return (
    <header className="barra-superior">
      <div>
        <p className="barra-superior__miga">{miga}</p>
        <h1 className="barra-superior__titulo">{titulo}</h1>
      </div>
      {acciones && <div className="barra-superior__acciones">{acciones}</div>}
    </header>
  )
}