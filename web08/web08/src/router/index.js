import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '../views/LoginView.vue'
import AdminHome from '../views/AdminHome.vue'
import UserHomeView from '../views/UserHomeView.vue'

// 路由表：/ 重定向到登录页，即项目首页为登录页面
const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/login' },
    { path: '/login', component: LoginView },
    // 管理员主页：用户管理、账户管理在同一页面内切换
    { path: '/admin', component: AdminHome },
    { path: '/user', component: UserHomeView },
  ],
})

export default router
