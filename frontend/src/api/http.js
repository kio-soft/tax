import axios from 'axios'
import { Notify } from 'quasar'
import { useAuthStore } from '@/stores/auth'
import router from '@/router'

const http = axios.create({
  baseURL: '/api',
  timeout: 15000
})

http.interceptors.request.use((config) => {
  const auth = useAuthStore()
  if (auth.token) {
    config.headers.Authorization = `Bearer ${auth.token}`
  }
  return config
})

http.interceptors.response.use(
  (resp) => {
    const data = resp.data
    if (data && typeof data === 'object' && 'code' in data) {
      if (data.code === 200) return data
      Notify.create({ type: 'negative', message: data.message || '请求失败' })
      return Promise.reject(new Error(data.message || '请求失败'))
    }
    return resp
  },
  (err) => {
    const status = err.response?.status
    const msg = err.response?.data?.message || err.message
    if (status === 401) {
      const auth = useAuthStore()
      auth.clear()
      Notify.create({ type: 'warning', message: '登录已过期，请重新登录' })
      router.replace('/login')
    } else {
      Notify.create({ type: 'negative', message: msg || '网络异常' })
    }
    return Promise.reject(err)
  }
)

export default http
