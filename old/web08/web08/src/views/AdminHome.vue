<template>
  <el-container class="layout">
    <!-- 要求 2(2)：顶端栏左侧系统名称，右侧登录用户名和头像 -->
    <el-header class="header">
      <span class="brand">银行管理系统</span>
      <div class="user-info">
        <el-avatar :size="30">
          <el-icon><User /></el-icon>
        </el-avatar>
        <span class="name">{{ user ? user.username : '未登录' }}</span>
      </div>
    </el-header>
    <el-container>
      <!-- 要求 2(3)：左侧菜单导航栏，包含用户管理、账户管理 -->
      <el-aside width="200px" class="aside">
        <!-- 要求 2(4)：监听 select 事件，点击菜单项切换主体内容 -->
        <el-menu
          default-active="users"
          @select="onSelect"
          background-color="#e8f5e9"
          text-color="#2e7d32"
          active-text-color="#1b5e20"
        >
          <el-menu-item index="users">用户管理</el-menu-item>
          <el-menu-item index="accounts">账户管理</el-menu-item>
        </el-menu>
      </el-aside>
      <!-- 要求 2(1)：右侧主体内容栏 -->
      <el-main class="main">
        <!-- 用户管理页签 -->
        <el-card v-if="active === 'users'" shadow="never">
          <template #header>
            <span>用户管理</span>
          </template>
          <el-table :data="users" stripe>
            <el-table-column prop="id" label="ID" width="80" align="center" />
            <el-table-column prop="username" label="用户名" />
            <el-table-column prop="role" label="角色" width="140" align="center">
              <template #default="{ row }">
                <!-- 管理员红标签，普通用户灰标签 -->
                <el-tag :type="row.role === '管理员' ? 'danger' : 'info'" effect="plain">
                  {{ row.role }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="120" align="center">
              <template #default="{ row }">
                <!-- 正常绿标签，冻结橙标签 -->
                <el-tag :type="row.status === '正常' ? 'success' : 'warning'">
                  {{ row.status }}
                </el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
        <!-- 账户管理页签 -->
        <el-card v-else shadow="never">
          <template #header>
            <span>账户管理</span>
          </template>
          <el-table :data="accounts" stripe>
            <el-table-column prop="id" label="ID" width="80" align="center" />
            <el-table-column prop="accountNo" label="账号" />
            <el-table-column prop="owner" label="户名" />
            <el-table-column prop="balance" label="余额（元）" align="right">
              <template #default="{ row }">
                <!-- 金额统一保留两位小数 -->
                {{ row.balance.toFixed(2) }}
              </template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="120" align="center">
              <template #default="{ row }">
                <!-- 正常绿标签，冻结橙标签 -->
                <el-tag :type="row.status === '正常' ? 'success' : 'warning'">
                  {{ row.status }}
                </el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
import request from '../api/request'

export default {
  name: 'AdminHome',
  data() {
    return {
      // 当前选中的菜单项
      active: 'users',
      // 登录时保存的用户信息，用于顶栏展示
      user: JSON.parse(sessionStorage.getItem('user') || 'null'),
      // 用户、账户列表数据
      users: [],
      accounts: [],
    }
  },
  mounted() {
    // 页面加载时请求两个列表
    this.loadUsers()
    this.loadAccounts()
  },
  methods: {
    // 要求 2(4)：点击菜单项切换主体内容
    onSelect(index) {
      this.active = index
    },
    // axios 获取用户列表
    async loadUsers() {
      this.users = (await request.get('/users')).data
    },
    // axios 获取账户列表
    async loadAccounts() {
      this.accounts = (await request.get('/accounts')).data
    },
  },
}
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
  color: #2e7d32;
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
  background: #e8f5e9;
}
.main {
  background: #f0f4ef;
}
</style>
