import { useState } from 'react'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { Apple, Pencil, Plus, Trash2 } from 'lucide-react'
import BarraSuperior from '../../componentes/BarraSuperior'
import Boton from '../../componentes/Boton'
import Tarjeta from '../../componentes/Tarjeta'
import Etiqueta from '../../componentes/Etiqueta'
import Modal from '../../componentes/Modal'
import DialogoConfirmar from '../../componentes/DialogoConfirmar'
import FormularioProducto from './FormularioProducto'
import {
  listarProductos, desactivarProducto, activarProducto, eliminarProducto, type Producto,
} from '../../api/productos'
import { mensajeDeError } from '../../api/cliente'

type Filtro = 'activos' | 'inactivos' | 'todos'
type Accion = 'activar' | 'desactivar' | 'eliminar'

// Textos de la ventana de confirmación según la acción
const textos: Record<Accion, { titulo: string; boton: string; mensaje: (nombre: string) => string; peligro: boolean }> = {
  desactivar: {
    titulo: 'Desactivar producto', boton: 'Sí, desactivar', peligro: true,
    mensaje: (n) => `"${n}" ya no se podrá vender ni pedir. Su historial se conserva y puedes activarlo de nuevo cuando quieras.`,
  },
  activar: {
    titulo: 'Activar producto', boton: 'Sí, activar', peligro: false,
    mensaje: (n) => `"${n}" volverá a estar disponible para vender y pedir en todas las sedes.`,
  },
  eliminar: {
    titulo: 'Eliminar producto', boton: 'Sí, eliminar', peligro: true,
    mensaje: (n) => `"${n}" se borrará para siempre. Solo es posible si nunca se ha vendido, pedido ni movido en inventario.`,
  },
}

export default function Productos() {
  const consultas = useQueryClient()
  const [busqueda, setBusqueda] = useState('')
  const [filtro, setFiltro] = useState<Filtro>('activos')
  const [modalAbierto, setModalAbierto] = useState(false)
  const [editando, setEditando] = useState<Producto | null>(null)
  // Qué se va a hacer y con qué producto; null = ventana de confirmación cerrada
  const [pendiente, setPendiente] = useState<{ producto: Producto; accion: Accion } | null>(null)

  const { data: productos = [], isLoading, isError, error } = useQuery({
    queryKey: ['productos'],
    queryFn: listarProductos,
  })

  const ejecutar = useMutation({
    mutationFn: ({ producto, accion }: { producto: Producto; accion: Accion }) => {
      if (accion === 'activar') return activarProducto(producto.id)
      if (accion === 'desactivar') return desactivarProducto(producto.id)
      return eliminarProducto(producto.id)
    },
    onSuccess: () => {
      consultas.invalidateQueries({ queryKey: ['productos'] })
      setPendiente(null)
    },
  })

  function pedirConfirmacion(producto: Producto, accion: Accion) {
    ejecutar.reset()   // borra el error de un intento anterior
    setPendiente({ producto, accion })
  }
  function abrirNuevo() { setEditando(null); setModalAbierto(true) }
  function abrirEditar(p: Producto) { setEditando(p); setModalAbierto(true) }

  const cantidad = {
    activos: productos.filter((p) => p.activo).length,
    inactivos: productos.filter((p) => !p.activo).length,
    todos: productos.length,
  }
  const visibles = productos
    .filter((p) => filtro === 'todos' || (filtro === 'activos' ? p.activo : !p.activo))
    .filter((p) => p.nombre.toLowerCase().includes(busqueda.trim().toLowerCase()))

  const texto = pendiente ? textos[pendiente.accion] : null

  return (
    <>
      <BarraSuperior
        miga="Catálogo · todas las sedes"
        titulo="Productos"
        acciones={<Boton variante="principal" onClick={abrirNuevo}><Plus size={18} /> Nuevo producto</Boton>}
      />

      <div className="barra-filtros">
        <input className="buscador" type="search" placeholder="Buscar producto…" aria-label="Buscar producto"
          value={busqueda} onChange={(e) => setBusqueda(e.target.value)} />
        <div className="segmentado" role="group" aria-label="Filtrar por estado">
          {(['activos', 'inactivos', 'todos'] as Filtro[]).map((f) => (
            <button key={f} type="button" aria-pressed={filtro === f} onClick={() => setFiltro(f)}>
              {f[0].toUpperCase() + f.slice(1)} ({cantidad[f]})
            </button>
          ))}
        </div>
      </div>

      {isLoading && <p className="estado-vacio">Cargando productos…</p>}
      {isError && <div className="aviso-error" role="alert">{mensajeDeError(error)}</div>}
      {!isLoading && !isError && visibles.length === 0 && (
        <p className="estado-vacio">No hay productos que coincidan.</p>
      )}

      <div className="rejilla-productos">
        {visibles.map((p) => (
          <Tarjeta key={p.id} className={`producto ${p.activo ? '' : 'producto--inactivo'}`}>
            <div className="producto__imagen">
              {p.fotoUrl ? <img src={p.fotoUrl} alt={p.nombre} /> : <Apple size={48} strokeWidth={1.5} />}
            </div>
            <div className="producto__cuerpo">
              <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', gap: 8 }}>
                <span className="producto__nombre">{p.nombre}</span>
                <Etiqueta tipo={p.activo ? 'exito' : 'neutro'} texto={p.activo ? 'Activo' : 'Inactivo'} />
              </div>
              <div className="producto__acciones">
                <Boton pequeno onClick={() => abrirEditar(p)}><Pencil size={14} /> Editar</Boton>
                {p.activo ? (
                  <Boton pequeno variante="peligro" onClick={() => pedirConfirmacion(p, 'desactivar')}>Desactivar</Boton>
                ) : (
                  <>
                    <Boton pequeno variante="principal" onClick={() => pedirConfirmacion(p, 'activar')}>Activar</Boton>
                    <Boton pequeno variante="peligro" onClick={() => pedirConfirmacion(p, 'eliminar')}
                      aria-label={`Eliminar ${p.nombre}`} title="Eliminar"><Trash2 size={14} /></Boton>
                  </>
                )}
              </div>
            </div>
          </Tarjeta>
        ))}
      </div>

      <Modal titulo={editando ? 'Editar producto' : 'Nuevo producto'} abierto={modalAbierto}
        alCerrar={() => setModalAbierto(false)}>
        <FormularioProducto key={editando?.id ?? 'nuevo'} producto={editando}
          alTerminar={() => setModalAbierto(false)} />
      </Modal>

      <DialogoConfirmar
        abierto={pendiente !== null}
        titulo={texto?.titulo ?? ''}
        mensaje={pendiente && texto ? texto.mensaje(pendiente.producto.nombre) : ''}
        textoConfirmar={texto?.boton ?? ''}
        peligro={texto?.peligro ?? false}
        cargando={ejecutar.isPending}
        error={ejecutar.isError ? mensajeDeError(ejecutar.error) : undefined}
        alConfirmar={() => pendiente && ejecutar.mutate(pendiente)}
        alCancelar={() => setPendiente(null)}
      />
    </>
  )
}