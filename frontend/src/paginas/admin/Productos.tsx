import { useState } from 'react'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { Apple, Pencil, Plus } from 'lucide-react'
import BarraSuperior from '../../componentes/BarraSuperior'
import Boton from '../../componentes/Boton'
import Tarjeta from '../../componentes/Tarjeta'
import Etiqueta from '../../componentes/Etiqueta'
import Modal from '../../componentes/Modal'
import DialogoConfirmar from '../../componentes/DialogoConfirmar'
import FormularioProducto from './FormularioProducto'
import { listarProductos, desactivarProducto, activarProducto, type Producto } from '../../api/productos'
import { mensajeDeError } from '../../api/cliente'

type Filtro = 'activos' | 'inactivos' | 'todos'

export default function Productos() {
  const consultas = useQueryClient()
  const [busqueda, setBusqueda] = useState('')
  const [filtro, setFiltro] = useState<Filtro>('activos')
  const [modalAbierto, setModalAbierto] = useState(false)
  const [editando, setEditando] = useState<Producto | null>(null)
  // El producto al que se le va a cambiar el estado (activar o desactivar); null = diálogo cerrado
  const [porCambiar, setPorCambiar] = useState<Producto | null>(null)

  const { data: productos = [], isLoading, isError, error } = useQuery({
    queryKey: ['productos'],
    queryFn: listarProductos,
  })

  const cambiarEstado = useMutation({
    mutationFn: (p: Producto) => (p.activo ? desactivarProducto(p.id) : activarProducto(p.id)),
    onSuccess: () => {
      consultas.invalidateQueries({ queryKey: ['productos'] })
      setPorCambiar(null)
    },
  })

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
                {p.activo
                  ? <Boton pequeno variante="peligro" onClick={() => setPorCambiar(p)}>Desactivar</Boton>
                  : <Boton pequeno variante="principal" onClick={() => setPorCambiar(p)}>Activar</Boton>}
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
        abierto={porCambiar !== null}
        peligro={porCambiar?.activo ?? false}
        titulo={porCambiar?.activo ? 'Desactivar producto' : 'Activar producto'}
        mensaje={porCambiar?.activo
          ? `"${porCambiar.nombre}" ya no se podrá vender ni pedir. Su historial de ventas se conserva y puedes activarlo de nuevo cuando quieras.`
          : `"${porCambiar?.nombre}" volverá a estar disponible para vender y pedir en todas las sedes.`}
        textoConfirmar={porCambiar?.activo ? 'Sí, desactivar' : 'Sí, activar'}
        cargando={cambiarEstado.isPending}
        alConfirmar={() => porCambiar && cambiarEstado.mutate(porCambiar)}
        alCancelar={() => { setPorCambiar(null); cambiarEstado.reset() }}
      />
      {cambiarEstado.isError && <div className="aviso-error" role="alert">{mensajeDeError(cambiarEstado.error)}</div>}
    </>
  )
}