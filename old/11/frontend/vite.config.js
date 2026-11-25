// Vite 配置：前端跑在 7993 端口
// 默认连接后端：/api 请求代理到 Spring Boot 的 6995
// 纯前端模式（src/config.js 中 PURE_FRONTEND_MODE = true）不会发起网络请求，代理不生效也无影响
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 7993,
    proxy: {
      '/api': {
        target: 'http://localhost:6995',
        changeOrigin: true,
      },
    },
  },
})
