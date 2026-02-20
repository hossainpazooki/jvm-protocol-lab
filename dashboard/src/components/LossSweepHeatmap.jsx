export default function LossSweepHeatmap({ experiments }) {
  // Group experiments by algorithm × loss rate
  const grid = {}
  experiments.forEach((exp) => {
    const key = `${exp.algorithm}-${exp.lossRate}`
    if (!grid[key]) {
      grid[key] = { algorithm: exp.algorithm, lossRate: exp.lossRate, throughputs: [] }
    }
    exp.runs?.forEach((r) => grid[key].throughputs.push(r.throughputMbps))
  })

  const rows = Object.values(grid).map((cell) => ({
    ...cell,
    avgThroughput: cell.throughputs.reduce((a, b) => a + b, 0) / cell.throughputs.length,
  }))

  const algorithms = [...new Set(rows.map((r) => r.algorithm))]
  const lossRates = [...new Set(rows.map((r) => r.lossRate))].sort()

  const getColor = (value, max) => {
    const ratio = max > 0 ? value / max : 0
    const g = Math.round(200 * ratio)
    return `rgb(${200 - g}, ${g + 55}, 100)`
  }

  const maxThroughput = Math.max(...rows.map((r) => r.avgThroughput), 1)

  return (
    <div className="bg-white p-6 rounded shadow col-span-2">
      <h2 className="text-xl font-semibold mb-4">Loss Sweep Heatmap</h2>
      <table className="w-full border-collapse">
        <thead>
          <tr>
            <th className="border p-2">Algorithm \ Loss</th>
            {lossRates.map((lr) => (
              <th key={lr} className="border p-2">{(lr * 100).toFixed(0)}%</th>
            ))}
          </tr>
        </thead>
        <tbody>
          {algorithms.map((alg) => (
            <tr key={alg}>
              <td className="border p-2 font-medium">{alg}</td>
              {lossRates.map((lr) => {
                const cell = rows.find((r) => r.algorithm === alg && r.lossRate === lr)
                const value = cell?.avgThroughput || 0
                return (
                  <td
                    key={lr}
                    className="border p-2 text-center"
                    style={{ backgroundColor: getColor(value, maxThroughput) }}
                  >
                    {value.toFixed(1)} Mbps
                  </td>
                )
              })}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
