import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// 开发期前端 5177，后端 Tomcat 8011，通过 proxy 解决跨域
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5177,
    proxy: {
      // 所有 /api 接口转发给后端 Servlet
      '/api': {
        target: 'http://localhost:8011',
        changeOrigin: true
      },
      // 经典 JSP 欢迎页也转发（Session 走同一个域）
      '/welcome': {
        target: 'http://localhost:8011',
        changeOrigin: true
      }
    }
  }
})
