import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '../views/LoginView.vue'
import AdminHome from '../views/AdminHome.vue'
import UserManageView from '../views/UserManageView.vue'
import AccountManageView from '../views/AccountManageView.vue'
import UserHomeView from '../views/UserHomeView.vue'

// 路由表：/ 重定向到登录页，即项目首页为登录页面
const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/login' },
    { path: '/login', component: LoginView },
    {
      path: '/admin',
      component: AdminHome,
      // 管理员主页默认展示用户管理
      redirect: '/admin/users',
      children: [
        { path: 'users', component: UserManageView },
        { path: 'accounts', component: AccountManageView },
      ],
    },
    { path: '/user', component: UserHomeView },
  ],
})

export default router
