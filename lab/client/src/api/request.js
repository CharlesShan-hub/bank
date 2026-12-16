import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from '../router'

// 统一带上 /api 前缀，配合 vite proxy 转发到 Tomcat 8011
const request = axios.create({
  baseURL: '/api',
  timeout: 5000
})

// 请求拦截器（同源部署 Session 自动携带，无需额外处理）
request.interceptors.request.use((config) => config)

// 响应拦截器：统一处理 401 未登录和业务错误
request.interceptors.response.use(
  (response) => {
    const result = response.data
    if (result.code !== 200) {
      ElMessage.error(result.message || '操作失败')
      return Promise.reject(new Error(result.message))
    }
    return response
  },
  (error) => {
    if (error.response && error.response.status === 401) {
      // 过滤器拦截的未登录请求：清状态跳回登录页
      localStorage.removeItem('user')
      ElMessage.error('未登录或登录已过期，请重新登录')
      router.push('/login')
    } else {
      ElMessage.error('网络异常，请稍后重试')
    }
    return Promise.reject(error)
  }
)

export default request
