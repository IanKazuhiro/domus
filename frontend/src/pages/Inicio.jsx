import { useEffect, useState } from 'react'
import { buscarStatus } from '../services/api.js'

export default function Inicio() {
  const [status, setStatus] = useState('verificando...')

  useEffect(() => {
    buscarStatus()
      .then((dados) => setStatus(dados.status))
      .catch(() => setStatus('indisponível'))
  }, [])

  return (
    <main>
      <h1>Domus</h1>
      <p>API: {status}</p>
    </main>
  )
}
