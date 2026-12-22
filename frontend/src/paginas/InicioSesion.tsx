import { useState, type FormEvent } from 'react'
import { Navigate, useNavigate } from 'react-router-dom'
import { Eye, EyeOff, ArrowRight } from 'lucide-react'
import Logo from '../componentes/Logo'
import Boton from '../componentes/Boton'
import { usarSesion } from '../sesion/contexto'
import { rutaInicio } from '../sesion/rutas'
import { mensajeDeError } from '../api/cliente'

export default function InicioSesion() {
  const { sesion, entrar } = usarSesion()
  const navegar = useNavigate()
  const [email, setEmail] = useState('')
  const [clave, setClave] = useState('')
  const [verClave, setVerClave] = useState(false)
  const [cargando, setCargando] = useState(false)
  const [error, setError] = useState('')

  // Si ya hay sesión, no tiene sentido ver el login: va directo a su panel
  if (sesion) return <Navigate to={rutaInicio(sesion.rol)} replace />

  async function enviar(evento: FormEvent<HTMLFormElement>) {
    evento.preventDefault()   // evita que el navegador recargue la página
    setError('')
    setCargando(true)
    try {
      const nueva = await entrar(email, clave)
      navegar(rutaInicio(nueva.rol), { replace: true })
    } catch (err) {
      setError(mensajeDeError(err, 'Correo o contraseña incorrectos.'))
    } finally {
      setCargando(false)
    }
  }

  return (
    <div className="login">
      <section className="login__formulario">
        <Logo />
        <form className="login__caja" onSubmit={enviar}>
          <div style={{ display: 'flex', flexDirection: 'column', gap: 10 }}>
            <h1 className="login__titulo">Bienvenido de nuevo</h1>
            <p className="login__texto">Ingresa con el correo y la contraseña que te asignó el administrador.</p>
          </div>

          {error && <div className="aviso-error" role="alert">{error}</div>}

          <div className="campo">
            <label htmlFor="correo">Correo</label>
            <input id="correo" type="email" required autoComplete="username" placeholder="nombre@vidasana.com"
              value={email} onChange={(e) => setEmail(e.target.value)} />
          </div>

          <div className="campo">
            <label htmlFor="clave">Contraseña</label>
            <div className="login__clave">
              <input id="clave" type={verClave ? 'text' : 'password'} required autoComplete="current-password"
                value={clave} onChange={(e) => setClave(e.target.value)} />
              <button type="button" className="login__ver" onClick={() => setVerClave(!verClave)}
                aria-label={verClave ? 'Ocultar contraseña' : 'Mostrar contraseña'}>
                {verClave ? <EyeOff size={18} /> : <Eye size={18} />}
              </button>
            </div>
          </div>

          <Boton type="submit" variante="principal" disabled={cargando} style={{ height: 50, fontSize: 15 }}>
            {cargando ? 'Ingresando…' : <>Ingresar <ArrowRight size={18} /></>}
          </Boton>
        </form>
        <p className="login__pie">© 2026 Vida Sana · Productos naturales</p>
      </section>

      <section className="login__panel" aria-label="Sobre Vida Sana">
        <svg className="login__manzana" viewBox="0 0 48 48" aria-hidden="true">
          <path d="M24 15.2c-3.4-3-10.6-3.6-14.5 1.4-3.9 5-3.6 13 .6 19.3 3 4.6 6.6 7.2 9.9 6.3 1.6-.4 2.6-1 4-1s2.4.6 4 1c3.3.9 6.9-1.7 9.9-6.3 4.2-6.3 4.5-14.3.6-19.3-3.9-5-11.1-4.4-14.5-1.4Z" fill="rgba(125,194,66,.10)" />
          <path d="M24 15.6c-.2-3.6.9-6.8 3.4-9.4" />
          <path d="M26.4 10.4c1.6-4.1 5.6-6.2 10.4-5.6-1.3 4.4-5.4 6.9-10.4 5.6Z" />
        </svg>
        <p className="login__frase">Ventas, cartera y comisiones de las tres sedes, con las cuentas hechas.</p>
        <ul className="login__sedes">
          <li><b>VVC</b>Villavicencio</li>
          <li><b>SMR</b>Santa Marta</li>
          <li><b>GRN</b>Granada</li>
        </ul>
      </section>
    </div>
  )
}