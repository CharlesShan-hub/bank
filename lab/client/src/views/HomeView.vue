<template>
  <el-container class="layout">
    <!-- 顶端栏：系统名称 + 当前用户 + 退出 -->
    <el-header class="header">
      <span class="brand">校园社团管理系统</span>
      <div class="right">
        <el-button link type="primary" @click="openJsp">JSP 欢迎页</el-button>
        <el-icon><User /></el-icon>
        <span>{{ user ? user.realName : '' }}（{{ roleName }}）</span>
        <el-button link @click="logout">退出</el-button>
      </div>
    </el-header>
    <el-container>
      <!-- 左侧菜单：router 模式，点击跳转子路由 -->
      <el-aside width="200px">
        <el-menu router :default-active="$route.path" class="menu">
          <el-menu-item index="/club">
            <el-icon><School /></el-icon>社团管理
          </el-menu-item>
          <el-menu-item index="/activity">
            <el-icon><Flag /></el-icon>活动发布
          </el-menu-item>
          <el-menu-item index="/sign">
            <el-icon><Tickets /></el-icon>活动报名
          </el-menu-item>
        </el-menu>
      </el-aside>
      <!-- 右侧主体：子路由页面 -->
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../api/request'

const router = useRouter()
const user = JSON.parse(localStorage.getItem('user') || 'null')
const roleName = computed(() => (user && user.role === 'admin' ? '管理员' : '学生'))

/** 打开后端经典 JSP 欢迎页（请求转发 + JSTL 演示） */
function openJsp() {
  window.open('/welcome')
}

/** 退出登录：调后端销毁 Session，清本地状态回登录页 */
async function logout() {
  await request.post('/logout')
  localStorage.removeItem('user')
  ElMessage.success('已退出登录')
  router.push('/login')
}
</script>

<style scoped>
.layout {
  height: 100%;
}
.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: #fff;
  border-bottom: 1px solid #e4e7ed;
}
.brand {
  font-size: 18px;
  font-weight: bold;
  color: #409eff;
}
.right {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #606266;
}
.menu {
  height: 100%;
}
.el-main {
  background: #f2f5f9;
}
</style>
