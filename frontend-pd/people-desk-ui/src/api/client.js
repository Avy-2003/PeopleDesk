import axios from 'axios'

const make = (prefix) => {
  const instance = axios.create({ baseURL: prefix })
  instance.interceptors.request.use((config) => {
    const token = localStorage.getItem('token')
    if (token) config.headers.Authorization = `Bearer ${token}`
    return config
  })
  return instance
}

export const identityApi     = make('/identity')
export const employeeApi     = make('/employee')
export const organizationApi = make('/organization')
export const attendanceApi   = make('/attendance')