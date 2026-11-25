import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import App from './App.vue'
import router from './router'

// 创建 Vue 应用：注册路由和 Element Plus 组件库
createApp(App).use(router).use(ElementPlus).mount('#app')
