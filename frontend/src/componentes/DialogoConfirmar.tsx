import { TriangleAlert, CircleCheck } from 'lucide-react'
import Modal from './Modal'
import Boton from './Boton'

type Props = {
  abierto: boolean
  titulo: string
  mensaje: string
  textoConfirmar: string
  peligro?: boolean      // true = acción delicada (rojo), false = acción normal (verde)
  cargando?: boolean
  alConfirmar: () => void
  alCancelar: () => void
}

export default function DialogoConfirmar({
  abierto, titulo, mensaje, textoConfirmar, peligro = false, cargando = false, alConfirmar, alCancelar,
}: Props) {
  return (
    <Modal titulo={titulo} abierto={abierto} alCerrar={alCancelar}>
      <span className={`dialogo__icono ${peligro ? 'dialogo__icono--peligro' : 'dialogo__icono--normal'}`}>
        {peligro ? <TriangleAlert size={24} /> : <CircleCheck size={24} />}
      </span>
      <p className="dialogo__mensaje">{mensaje}</p>
      <div className="formulario__acciones">
        <Boton type="button" onClick={alCancelar} disabled={cargando}>Cancelar</Boton>
        <Boton type="button" variante={peligro ? 'oscuro' : 'principal'} onClick={alConfirmar} disabled={cargando}>
          {cargando ? 'Un momento…' : textoConfirmar}
        </Boton>
      </div>
    </Modal>
  )
}