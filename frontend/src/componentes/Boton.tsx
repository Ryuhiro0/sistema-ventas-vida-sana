import type { ButtonHTMLAttributes } from 'react'

// Las props del botón: su variante y su tamaño, más todo lo que acepta un <button> normal (onClick, disabled...).
type PropsBoton = ButtonHTMLAttributes<HTMLButtonElement> & {
  variante?: 'normal' | 'principal' | 'oscuro' | 'peligro'
  pequeno?: boolean
}

export default function Boton({ variante = 'normal', pequeno = false, className = '', ...resto }: PropsBoton) {
  const clases = ['boton', `boton--${variante}`, pequeno ? 'boton--pequeno' : '', className].join(' ')
  return <button className={clases} {...resto} />
}