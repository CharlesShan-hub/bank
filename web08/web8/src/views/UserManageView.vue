<template>
  <!-- 卡片包装，页面不显得太空 -->
  <el-card shadow="never">
    <template #header>
      <span>用户管理</span>
    </template>
    <!-- 用户列表：el-table 的 :data 绑定 axios 获取的数组 -->
    <el-table :data="users" border stripe>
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
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../api/request'

const users = ref([])

// 页面加载时请求用户列表
onMounted(async () => {
  users.value = (await request.get('/users')).data
})
</script>
