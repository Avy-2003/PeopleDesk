import { useEffect, useState } from 'react'
import { getEmployees } from '../api/employees'

export default function Dashboard() {
  const [employees, setEmployees] = useState([])
  const [error, setError] = useState('')

  useEffect(() => {
    getEmployees().then(setEmployees).catch(() => setError('Could not load employees'))
  }, [])

  return (
    <div className="p-8">
      <h1 className="text-2xl font-bold text-slate-800 mb-4">Employees</h1>
      {error && <p className="text-red-600 mb-4">{error}</p>}

      <table className="w-full bg-white rounded-xl shadow text-left">
        <thead className="text-sm text-slate-500 border-b">
          <tr>
            <th className="p-3">Code</th>
            <th className="p-3">Name</th>
            <th className="p-3">Email</th>
            <th className="p-3">Status</th>
          </tr>
        </thead>
        <tbody>
          {employees.map((e) => (
            <tr key={e.id} className="border-b last:border-0">
              <td className="p-3">{e.employeeCode}</td>
              <td className="p-3">{e.firstName} {e.lastName}</td>
              <td className="p-3">{e.email}</td>
              <td className="p-3">{e.status}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}