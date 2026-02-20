import { useState, useEffect } from 'react'
import ExperimentForm from './components/ExperimentForm'
import CwndChart from './components/CwndChart'
import ThroughputComparison from './components/ThroughputComparison'
import LossSweepHeatmap from './components/LossSweepHeatmap'
import { fetchExperiments } from './api/experimentApi'

export default function App() {
  const [experiments, setExperiments] = useState([])
  const [selected, setSelected] = useState(null)

  useEffect(() => {
    fetchExperiments().then(setExperiments)
  }, [])

  return (
    <div className="min-h-screen bg-gray-50 p-8">
      <h1 className="text-3xl font-bold mb-8">JVM Protocol Lab</h1>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
        <ExperimentForm onCreated={(exp) => setExperiments([...experiments, exp])} />

        <div>
          <h2 className="text-xl font-semibold mb-4">Experiments</h2>
          <ul className="space-y-2">
            {experiments.map((exp) => (
              <li
                key={exp.id}
                onClick={() => setSelected(exp)}
                className="p-3 bg-white rounded shadow cursor-pointer hover:bg-blue-50"
              >
                {exp.name} — {exp.algorithm} @ {(exp.lossRate * 100).toFixed(0)}% loss
              </li>
            ))}
          </ul>
        </div>

        {selected && (
          <>
            <CwndChart experiment={selected} />
            <ThroughputComparison experiments={experiments} />
            <LossSweepHeatmap experiments={experiments} />
          </>
        )}
      </div>
    </div>
  )
}
