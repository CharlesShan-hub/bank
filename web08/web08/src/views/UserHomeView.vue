<template>
  <div class="home">
    <el-card class="card" shadow="never">
      <!-- 普通用户主页：登录成功后的分流目的地 -->
      <h2>欢迎回来，{{ user ? user.username : '游客' }}</h2>
      <p class="sub">您以普通用户身份登录</p>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'UserHomeView',
  data() {
    return {
      // 登录时保存的用户信息
      user: JSON.parse(sessionStorage.getItem('user') || 'null'),
    }
  },
}
</script>

<style scoped>
.home {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f2f5f9;
}
.card {
  width: 420px;
  text-align: center;
}
.sub {
  color: #909399;
  font-size: 13px;
}
</style>
