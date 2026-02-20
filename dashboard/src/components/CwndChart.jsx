import { LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts'

export default function CwndChart({ experiment }) {
  // Parse cwnd trace from first run (JSON array of [timestamp, cwnd])
  const run = experiment.runs?.[0]
  if (!run) return <p>No run data available</p>

  let data = []
  try {
    const trace = JSON.parse(run.cwndTrace || '[]')
    data = trace.map(([time, cwnd]) => ({ time, cwnd }))
  } catch {
    return <p>Invalid cwnd trace data</p>
  }

  return (
    <div className="bg-white p-6 rounded shadow">
      <h2 className="text-xl font-semibold mb-4">Congestion Window Trace</h2>
      <ResponsiveContainer width="100%" height={300}>
        <LineChart data={data}>
          <CartesianGrid strokeDasharray="3 3" />
          <XAxis dataKey="time" label={{ value: 'Time (ms)', position: 'bottom' }} />
          <YAxis label={{ value: 'cwnd (packets)', angle: -90, position: 'insideLeft' }} />
          <Tooltip />
          <Legend />
          <Line type="monotone" dataKey="cwnd" stroke="#2563eb" dot={false} />
        </LineChart>
      </ResponsiveContainer>
    </div>
  )
}
