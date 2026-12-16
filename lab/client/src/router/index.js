import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  // 登录页
  { path: '/login', component: () => import('../views/LoginView.vue') },
  // 主页布局，主体区放三个模块子页面
  {
    path: '/',
    component: () => import('../views/HomeView.vue'),
    redirect: '/club',
    children: [
      { path: 'club', component: () => import('../views/ClubView.vue') },
      { path: 'activity', component: () => import('../views/ActivityView.vue') },
      { path: 'sign', component: () => import('../views/SignView.vue') }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 全局路由守卫：没登录只能停留在登录页
router.beforeEach((to) => {
  const user = localStorage.getItem('user')
  if (!user && to.path !== '/login') {
    return '/login'
  }
  if (user && to.path === '/login') {
    return '/'
  }
})

export default router
