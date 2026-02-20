const API_BASE = '/api/experiments'

export async function fetchExperiments() {
  const res = await fetch(API_BASE)
  return res.json()
}

export async function createExperiment(data) {
  const res = await fetch(API_BASE, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  })
  return res.json()
}

export async function fetchComparison(algorithms, lossRate) {
  const params = new URLSearchParams()
  algorithms.forEach((a) => params.append('algorithms', a))
  params.append('lossRate', lossRate)
  const res = await fetch(`${API_BASE}/compare?${params}`)
  return res.json()
}
