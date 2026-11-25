// 真实后端接口层：请求 Spring Boot 服务（开发环境由 Vite 把 /api 代理到 6995）
// 失败统一弹窗提示后抛出，视图层的 catch 保持为空即可
import { ElMessage } from 'element-plus'

const BASE = '/api'

/** 统一请求封装：非 2xx 时读取后端返回的 message 字段并弹窗 */
async function request(method, path, body) {
  let resp
  try {
    resp = await fetch(BASE + path, {
      method,
      headers: body ? { 'Content-Type': 'application/json' } : undefined,
      body: body ? JSON.stringify(body) : undefined,
    })
  } catch {
    ElMessage.error('网络异常，请确认后端服务已启动')
    throw new Error('网络异常')
  }
  const data = await resp.json().catch(() => ({}))
  if (!resp.ok) {
    const message = data.message || '操作失败'
    ElMessage.error(message)
    throw new Error(message)
  }
  return data
}

// ---------------- 必做：注册 / 登录 ----------------

export function register({ username, password }) {
  return request('POST', '/register', { username, password })
}

export function login({ username, password }) {
  return request('POST', '/login', { username, password })
}

// ---------------- 选做 2.1：用户管理 ----------------

export function listUsers() {
  return request('GET', '/users')
}

export function updateUser(id, { username, password }) {
  return request('PUT', `/users/${id}`, { username, password })
}

export function deleteUser(id) {
  return request('DELETE', `/users/${id}`)
}

// ---------------- 选做 2.2：账户管理 ----------------

export function listAccounts() {
  return request('GET', '/accounts')
}

export function updateAccount(id, { balance, status }) {
  return request('PUT', `/accounts/${id}`, { balance, status })
}

export function closeAccount(id) {
  return request('POST', `/accounts/${id}/close`)
}

// ---------------- 选做 2.3：普通用户主页 ----------------

export function getMyAccount(userId) {
  return request('GET', `/account/${userId}`)
}

export function deposit(userId, amount) {
  return request('POST', `/account/${userId}/deposit`, { amount })
}

export function withdraw(userId, amount) {
  return request('POST', `/account/${userId}/withdraw`, { amount })
}

export function transfer(userId, { toAccountNo, amount }) {
  return request('POST', `/account/${userId}/transfer`, { toAccountNo, amount })
}
