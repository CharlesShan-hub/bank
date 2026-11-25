import axios from 'axios'

// 统一的 axios 实例：所有接口都走 /api 前缀
// 开发环境下由 Vite 服务器内置的模拟接口响应（见 vite.config.js）
const request = axios.create({
  baseURL: '/api',
  timeout: 5000,
})

export default request
