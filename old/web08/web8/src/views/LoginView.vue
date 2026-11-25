<template>
  <div class="login-page">
    <el-card class="login-card">
      <h2 class="title">银行管理系统</h2>
      <!-- 要求 1(1)：el-form 登录表单，:model 绑定数据，v-model 双向绑定 -->
      <el-form ref="formRef" :model="form" :rules="rules">
        <el-form-item prop="username">
          <el-input v-model="form.username" :prefix-icon="User" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            v-model="form.password"
            type="password"
            show-password
            :prefix-icon="Lock"
            placeholder="请输入密码"
            @keyup.enter="login"
          />
        </el-form-item>
        <!-- 要求 1(2)：点击登录按钮调用 login 函数，发起 axios 请求验证 -->
        <el-button type="primary" class="btn" @click="login">登 录</el-button>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import request from '../api/request'

const router = useRouter()
const formRef = ref()

// 表单数据，双向绑定到输入框
const form = reactive({
  username: '',
  password: '',
})

// 非空校验规则
const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
}

// 要求 1(2)：登录函数，axios 请求 /api/login 验证用户名密码
async function login() {
  // 先做表单校验，未填写直接拦截
  await formRef.value.validate()
  try {
    const res = await request.post('/login', form)
    // 要求 1(3)：登录成功，保存用户信息并按角色跳转
    localStorage.setItem('user', JSON.stringify(res.data))
    ElMessage.success('登录成功')
    if (res.data.role === 'admin') {
      router.push('/admin') // 管理员 → 管理员主页
    } else {
      router.push('/user') // 普通用户 → 普通用户主页
    }
  } catch (err) {
    // 要求 1(4)：登录失败弹窗提示错误信息
    ElMessage.error(err.response?.data?.message || '登录失败')
  }
}
</script>

<style scoped>
.login-page {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #eef1f6;
}
.login-card {
  width: 380px;
  border-radius: 10px;
}
.title {
  text-align: center;
  color: #1c3faa;
  margin: 4px 0 20px;
}
.btn {
  width: 100%;
}
</style>
