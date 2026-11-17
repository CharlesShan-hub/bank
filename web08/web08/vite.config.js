import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// 模拟接口插件（本项目不依赖真实后端）
// Vite 开发服务器直接拦截 /api 开头的请求并返回模拟数据
// 前端仍然用 axios 正常发请求，效果与真实后端一致
function mockApi() {
  return {
    name: 'mock-api',
    configureServer(server) {
      server.middlewares.use('/api', (req, res) => {
        // 统一的响应小工具：设置状态码并输出 JSON
        const send = (code, data) => {
          res.statusCode = code
          res.setHeader('Content-Type', 'application/json')
          res.end(JSON.stringify(data))
        }
        // 收集请求体（登录时 axios POST 过来的用户名和密码）
        let body = ''
        req.on('data', (chunk) => (body += chunk))
        req.on('end', () => {
          const payload = body ? JSON.parse(body) : {}
          // 登录接口：校验用户名密码，返回角色
          if (req.url === '/login' && req.method === 'POST') {
            if (payload.username === 'admin' && payload.password === '123456') {
              send(200, { username: 'admin', role: 'admin' })
            } else if (payload.username === 'user' && payload.password === '123456') {
              send(200, { username: 'user', role: 'user' })
            } else {
              send(401, { message: '用户名或密码错误' })
            }
          } else if (req.url === '/users') {
            // 用户列表接口（管理员主页-用户管理）
            send(200, [
              { id: 1, username: 'admin', role: '管理员', status: '正常' },
              { id: 2, username: 'chenjing', role: '普通用户', status: '正常' },
              { id: 3, username: 'liuyang', role: '普通用户', status: '正常' },
              { id: 4, username: 'zhoumin', role: '普通用户', status: '冻结' },
              { id: 5, username: 'sunli', role: '普通用户', status: '正常' },
            ])
          } else if (req.url === '/accounts') {
            // 账户列表接口（管理员主页-账户管理）
            send(200, [
              { id: 1, accountNo: '622848020001', owner: 'chenjing', balance: 5600.0, status: '正常' },
              { id: 2, accountNo: '622848020002', owner: 'liuyang', balance: 23450.75, status: '正常' },
              { id: 3, accountNo: '622848020003', owner: 'zhoumin', balance: 120.0, status: '冻结' },
              { id: 4, accountNo: '622848020004', owner: 'sunli', balance: 78000.0, status: '正常' },
            ])
          } else {
            send(404, { message: '接口不存在' })
          }
        })
      })
    },
  }
}

export default defineConfig({
  plugins: [vue(), mockApi()],
  server: { port: 5176 },
})
