import { useState } from 'react'
import { createExperiment } from '../api/experimentApi'

export default function ExperimentForm({ onCreated }) {
  const [form, setForm] = useState({
    name: '',
    algorithm: 'reno',
    lossRate: 0,
    fileSizeBytes: 1048576,
    runs: 3,
  })

  const handleSubmit = async (e) => {
    e.preventDefault()
    const result = await createExperiment(form)
    onCreated(result)
  }

  return (
    <form onSubmit={handleSubmit} className="bg-white p-6 rounded shadow space-y-4">
      <h2 className="text-xl font-semibold">New Experiment</h2>

      <input
        type="text"
        placeholder="Experiment name"
        value={form.name}
        onChange={(e) => setForm({ ...form, name: e.target.value })}
        className="w-full border rounded p-2"
        required
      />

      <select
        value={form.algorithm}
        onChange={(e) => setForm({ ...form, algorithm: e.target.value })}
        className="w-full border rounded p-2"
      >
        <option value="reno">Reno</option>
        <option value="veno">Veno</option>
        <option value="cubic">Cubic</option>
      </select>

      <input
        type="number"
        placeholder="Loss rate (0-1)"
        step="0.01"
        min="0"
        max="1"
        value={form.lossRate}
        onChange={(e) => setForm({ ...form, lossRate: parseFloat(e.target.value) })}
        className="w-full border rounded p-2"
      />

      <input
        type="number"
        placeholder="Runs"
        min="1"
        value={form.runs}
        onChange={(e) => setForm({ ...form, runs: parseInt(e.target.value) })}
        className="w-full border rounded p-2"
      />

      <button type="submit" className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700">
        Run Experiment
      </button>
    </form>
  )
}
