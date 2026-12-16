import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as Icons from '@element-plus/icons-vue'
import App from './App.vue'
import router from './router'

const app = createApp(App)

// 所有 Element Plus 图标注册为全局组件
for (const [name, component] of Object.entries(Icons)) {
  app.component(name, component)
}

app.use(router)
app.use(ElementPlus)
app.mount('#app')
