type PropsEtiqueta = {
  texto: string
  tipo?: 'exito' | 'info' | 'error' | 'aviso' | 'neutro'
}

export default function Etiqueta({ texto, tipo = 'neutro' }: PropsEtiqueta) {
  return <span className={`etiqueta etiqueta--${tipo}`}>{texto}</span>
}