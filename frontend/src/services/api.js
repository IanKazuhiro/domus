export async function buscarStatus() {
  const resposta = await fetch('/api/status')
  if (!resposta.ok) {
    throw new Error(`Erro ${resposta.status}`)
  }
  return resposta.json()
}
