<template>
  <div class="login-page">
    <div class="login-box">
      <h2 class="title">银行管理系统</h2>
      <!-- 要求 1(1)：el-form 登录表单，:model 绑定数据，v-model 双向绑定 -->
      <el-form ref="formRef" :model="form" :rules="rules">
        <el-form-item prop="username">
          <el-input v-model="form.username" prefix-icon="User" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            v-model="form.password"
            type="password"
            show-password
            prefix-icon="Lock"
            placeholder="请输入密码"
            @keyup.enter="login"
          />
        </el-form-item>
        <!-- 要求 1(2)：点击登录按钮调用 login 函数，发起 axios 请求验证 -->
        <el-button type="primary" class="btn" :loading="loading" @click="login">登 录</el-button>
      </el-form>
      <p class="tip">提示：管理员 admin / 123456，普通用户 user / 123456</p>
    </div>
  </div>
</template>

<script>
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../api/request'

export default {
  name: 'LoginView',
  data() {
    return {
      // 登录按钮加载状态
      loading: false,
      // 表单数据，双向绑定到输入框
      form: { username: '', password: '' },
      // 非空校验规则
      rules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
      },
    }
  },
  methods: {
    // 要求 1(2)：登录函数，axios 请求 /api/login 验证用户名密码
    login() {
      // 先做表单校验，未填写直接拦截
      this.$refs.formRef.validate((valid) => {
        if (!valid) return
        this.loading = true
        request
          .post('/login', this.form)
          .then((res) => {
            // 要求 1(3)：登录成功，保存用户信息并按角色跳转
            sessionStorage.setItem('user', JSON.stringify(res.data))
            ElMessage.success('登录成功')
            this.$router.push(res.data.role === 'admin' ? '/admin' : '/user')
          })
          .catch((err) => {
            // 要求 1(4)：登录失败弹窗提示错误信息
            ElMessageBox.alert(err.response?.data?.message || '登录失败', '登录失败', {
              confirmButtonText: '确定',
            })
          })
          .finally(() => {
            this.loading = false
          })
      })
    },
  },
}
</script>

<style scoped>
.login-page {
  height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #e8f5e9;
}
.login-box {
  width: 340px;
  background: #fff;
  border-radius: 8px;
  padding: 32px 28px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}
.title {
  text-align: center;
  color: #2e7d32;
  margin: 0 0 20px;
}
.btn {
  width: 100%;
}
.tip {
  margin-top: 14px;
  font-size: 12px;
  color: #909399;
  text-align: center;
}
</style>
