import { useState, type FormEvent } from 'react'
import { useMutation, useQueryClient } from '@tanstack/react-query'
import Boton from '../../componentes/Boton'
import { crearProducto, actualizarProducto, type Producto, type DatosProducto } from '../../api/productos'
import { mensajeDeError, erroresDeCampos } from '../../api/cliente'

type Props = {
  producto: Producto | null   // null = producto nuevo
  alTerminar: () => void
}

type Errores = { nombre?: string; fotoUrl?: string }

export default function FormularioProducto({ producto, alTerminar }: Props) {
  const consultas = useQueryClient()
  const [nombre, setNombre] = useState(producto?.nombre ?? '')
  const [fotoUrl, setFotoUrl] = useState(producto?.fotoUrl ?? '')
  const [errores, setErrores] = useState<Errores>({})

  const guardar = useMutation({
    mutationFn: (datos: DatosProducto) =>
      producto ? actualizarProducto(producto.id, datos) : crearProducto(datos),
    onSuccess: () => {
      consultas.invalidateQueries({ queryKey: ['productos'] })
      alTerminar()
    },
    // Si el backend rechaza algún campo, lo mostramos debajo de ese campo
    onError: (error) => setErrores(erroresDeCampos(error)),
  })

  // Revisamos los datos antes de mandarlos, con nuestros propios mensajes
  function validar(): Errores {
    const e: Errores = {}
    if (!nombre.trim()) e.nombre = 'Escribe el nombre del producto.'
    else if (nombre.trim().length > 80) e.nombre = 'El nombre admite máximo 80 caracteres.'
    if (fotoUrl.trim() && !/^https?:\/\//.test(fotoUrl.trim())) e.fotoUrl = 'El enlace debe empezar por https://'
    return e
  }

  function enviar(evento: FormEvent<HTMLFormElement>) {
    evento.preventDefault()
    const encontrados = validar()
    setErrores(encontrados)
    if (Object.keys(encontrados).length > 0) return   // hay errores: no se envía
    guardar.mutate({ nombre: nombre.trim(), fotoUrl: fotoUrl.trim() || null })
  }

  const hayErroresDeCampo = Object.keys(errores).length > 0

  return (
    // noValidate apaga los globos del navegador: los mensajes los ponemos nosotros
    <form className="formulario" onSubmit={enviar} noValidate>
      {guardar.isError && !hayErroresDeCampo && (
        <div className="aviso-error" role="alert">{mensajeDeError(guardar.error)}</div>
      )}

      <div className="campo">
        <label htmlFor="nombre">Nombre del producto</label>
        <input id="nombre" value={nombre} placeholder="Ej.: Moringa"
          aria-invalid={!!errores.nombre} aria-describedby="error-nombre"
          onChange={(e) => { setNombre(e.target.value); setErrores({ ...errores, nombre: undefined }) }} />
        {errores.nombre && <span id="error-nombre" className="campo__error">{errores.nombre}</span>}
      </div>

      <div className="campo">
        <label htmlFor="foto">Enlace de la foto (opcional)</label>
        <input id="foto" value={fotoUrl} placeholder="https://…"
          aria-invalid={!!errores.fotoUrl} aria-describedby="error-foto"
          onChange={(e) => { setFotoUrl(e.target.value); setErrores({ ...errores, fotoUrl: undefined }) }} />
        {errores.fotoUrl
          ? <span id="error-foto" className="campo__error">{errores.fotoUrl}</span>
          : <span className="ayuda">Si no tiene foto, se muestra la manzana de Vida Sana.</span>}
      </div>

      <div className="formulario__acciones">
        <Boton type="button" onClick={alTerminar}>Cancelar</Boton>
        <Boton type="submit" variante="principal" disabled={guardar.isPending}>
          {guardar.isPending ? 'Guardando…' : producto ? 'Guardar cambios' : 'Crear producto'}
        </Boton>
      </div>
    </form>
  )
}