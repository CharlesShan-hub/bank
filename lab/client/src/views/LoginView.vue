<template>
  <div class="page">
    <el-card class="box">
      <template #header>
        <span class="title">校园社团管理系统</span>
      </template>

      <!-- 登录表单：双向绑定 + 校验 -->
      <el-form ref="formRef" :model="form" :rules="rules" label-width="70px">
        <el-form-item label="账号" prop="username">
          <el-input v-model="form.username" prefix-icon="User" placeholder="请输入账号" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="form.password" type="password" prefix-icon="Lock" show-password
                    placeholder="请输入密码" @keyup.enter="login" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width: 100%" @click="login">登 录</el-button>
        </el-form-item>
        <el-form-item>
          <el-button link type="primary" @click="dialogVisible = true">没有账号？去注册</el-button>
        </el-form-item>
      </el-form>

      <div class="tips">
        测试账号：admin / 123456（管理员）、zhangsan / 123456（学生）
      </div>
    </el-card>

    <!-- 注册弹窗 -->
    <el-dialog v-model="dialogVisible" title="注册新成员" width="420px">
      <el-form ref="regRef" :model="reg" :rules="regRules" label-width="80px">
        <el-form-item label="账号" prop="username">
          <el-input v-model="reg.username" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="reg.password" show-password />
        </el-form-item>
        <el-form-item label="真实姓名" prop="realName">
          <el-input v-model="reg.realName" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="register">注册</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../api/request'

const router = useRouter()
const formRef = ref()  // 登录表单引用（点登录前用来校验）
const regRef = ref()   // 注册表单引用（点注册前用来校验）

// 登录表单数据 + 非空校验规则
const form = reactive({ username: '', password: '' })
const rules = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const dialogVisible = ref(false)
const reg = reactive({ username: '', password: '', realName: '' })
const regRules = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  realName: [{ required: true, message: '请输入真实姓名', trigger: 'blur' }]
}

/** 登录：成功后用户信息存入本地，跳转主页 */
async function login() {
  await formRef.value.validate()
  const { data } = await request.post('/login', form)
  localStorage.setItem('user', JSON.stringify(data.data))
  ElMessage.success('登录成功')
  router.push('/')
}

/** 注册：成功后关闭弹窗 */
async function register() {
  await regRef.value.validate()
  await request.post('/register', reg)
  ElMessage.success('注册成功，请登录')
  dialogVisible.value = false
  form.username = reg.username
}
</script>

<style scoped>
.page {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #e0f0ff 0%, #e8f5e9 100%);
}
.box {
  width: 400px;
  border-radius: 12px;
  box-shadow: 0 8px 24px rgba(64, 128, 255, 0.15);
}
.title {
  font-size: 18px;
  font-weight: bold;
  color: #409eff;
}
/* 卡片头部文字居中 */
.box :deep(.el-card__header) {
  text-align: center;
  border-bottom: none;
  padding-bottom: 0;
}
.tips {
  color: #909399;
  font-size: 12px;
  text-align: center;
}
</style>
