import { employeeApi } from './client'

export const getEmployees = () => employeeApi.get('/api/employees').then(r => r.data)
export const getEmployee  = (id) => employeeApi.get(`/api/employees/${id}`).then(r => r.data)