<template>
  <!-- 卡片包装，页面不显得太空 -->
  <el-card shadow="never">
    <template #header>
      <span>账户管理</span>
    </template>
    <!-- 账户列表：el-table 的 :data 绑定 axios 获取的数组 -->
    <el-table :data="accounts" border stripe>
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
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '../api/request'

const accounts = ref([])

// 页面加载时请求账户列表
onMounted(async () => {
  accounts.value = (await request.get('/accounts')).data
})
</script>
