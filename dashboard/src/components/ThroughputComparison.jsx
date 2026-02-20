import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts'

export default function ThroughputComparison({ experiments }) {
  const data = experiments.map((exp) => {
    const avgThroughput =
      exp.runs?.reduce((sum, r) => sum + r.throughputMbps, 0) / (exp.runs?.length || 1)
    return {
      name: `${exp.algorithm} @ ${(exp.lossRate * 100).toFixed(0)}%`,
      throughput: avgThroughput.toFixed(2),
    }
  })

  return (
    <div className="bg-white p-6 rounded shadow">
      <h2 className="text-xl font-semibold mb-4">Throughput Comparison</h2>
      <ResponsiveContainer width="100%" height={300}>
        <BarChart data={data}>
          <CartesianGrid strokeDasharray="3 3" />
          <XAxis dataKey="name" />
          <YAxis label={{ value: 'Mbps', angle: -90, position: 'insideLeft' }} />
          <Tooltip />
          <Legend />
          <Bar dataKey="throughput" fill="#2563eb" />
        </BarChart>
      </ResponsiveContainer>
    </div>
  )
}
