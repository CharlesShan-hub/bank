<template>
  <el-container class="layout">
    <!-- 要求 2(2)：顶端栏左侧系统名称，右侧登录用户名和头像 -->
    <el-header class="header">
      <span class="brand">银行管理系统</span>
      <div class="user-info">
        <el-avatar :size="30">{{ user?.username?.charAt(0).toUpperCase() }}</el-avatar>
        <span class="name">{{ user?.username }}</span>
      </div>
    </el-header>
    <el-container>
      <!-- 要求 2(3)：左侧菜单导航栏，包含用户管理、账户管理 -->
      <el-aside width="200px" class="aside">
        <!-- 要求 2(4)：router 模式，点击菜单项切换右侧主体内容 -->
        <el-menu
          router
          :default-active="$route.path"
          background-color="#263445"
          text-color="#bfcbd9"
          active-text-color="#409eff"
        >
          <el-menu-item index="/admin/users">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/accounts">
            <el-icon><CreditCard /></el-icon>
            <span>账户管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <!-- 要求 2(1)：右侧主体内容栏 -->
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { User, CreditCard } from '@element-plus/icons-vue'

// 登录时保存的用户信息，用于顶栏展示
const user = JSON.parse(localStorage.getItem('user') || 'null')
</script>

<style scoped>
.layout {
  min-height: 100vh;
}
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
}
.brand {
  font-weight: bold;
  font-size: 16px;
  letter-spacing: 1px;
  color: #14447c;
}
.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
}
.name {
  font-size: 14px;
  color: #303133;
}
.aside {
  background: #263445;
}
.main {
  background: #f2f5f9;
}
</style>
