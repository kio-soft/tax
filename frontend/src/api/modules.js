import http from './http'

export const authApi = {
  login: (data) => http.post('/auth/login', data),
  me: () => http.get('/auth/me'),
  logout: () => http.post('/auth/logout')
}

const buildCrud = (base) => ({
  list: (params) => http.get(base, { params }),
  all: () => http.get(`${base}/all`),
  get: (id) => http.get(`${base}/${id}`),
  create: (data) => http.post(base, data),
  update: (id, data) => http.put(`${base}/${id}`, data),
  remove: (id) => http.delete(`${base}/${id}`)
})

export const individualApi = buildCrud('/individual-tax-residents')
export const institutionApi = buildCrud('/institution-tax-residents')
export const controllerApi = buildCrud('/controller-tax-residents')
export const financialInstitutionApi = buildCrud('/financial-institutions')
export const financialAccountApi = buildCrud('/financial-accounts')
