// 接口统一出口：按 src/config.js 的 PURE_FRONTEND_MODE 决定使用哪套实现
// true  → bank.mock.js（浏览器 localStorage）
// false → bank.http.js（Spring Boot + MySQL，默认）
import { PURE_FRONTEND_MODE } from '../config'

let implPromise = null

// 按需加载：纯前端模式下不会加载 http 实现，真实后端模式下不会初始化本地数据库
function impl() {
  if (!implPromise) {
    implPromise = PURE_FRONTEND_MODE ? import('./bank.mock') : import('./bank.http')
  }
  return implPromise
}

// 把调用转发给当前实现，保持与原接口一致的 Promise 返回
const forward = (name) => (...args) => impl().then((module) => module[name](...args))

export const register = forward('register')
export const login = forward('login')
export const listUsers = forward('listUsers')
export const updateUser = forward('updateUser')
export const deleteUser = forward('deleteUser')
export const listAccounts = forward('listAccounts')
export const updateAccount = forward('updateAccount')
export const closeAccount = forward('closeAccount')
export const getMyAccount = forward('getMyAccount')
export const deposit = forward('deposit')
export const withdraw = forward('withdraw')
export const transfer = forward('transfer')
