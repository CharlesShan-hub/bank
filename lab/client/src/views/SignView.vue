<template>
  <el-card shadow="never">
    <template #header>
      <span>活动报名管理</span>
    </template>

    <el-tabs>
      <!-- 管理员：多对多查询一，活动 -> 报名用户 -->
      <el-tab-pane v-if="isAdmin" label="活动报名者">
        <div class="filter">
          <el-select v-model="activityId" placeholder="选择活动" style="width: 280px">
            <el-option v-for="a in activities" :key="a.id"
                       :label="`${a.title}（${a.clubName}）`" :value="a.id" />
          </el-select>
          <el-button type="primary" @click="loadSignUsers">查询报名者</el-button>
        </div>
        <el-table :data="signUsers" border>
          <el-table-column prop="username" label="账号" />
          <el-table-column prop="realName" label="姓名" />
          <el-table-column prop="role" label="身份" width="120" align="center">
            <template #default="{ row }">
              <el-tag :type="row.role === 'admin' ? 'danger' : 'info'" effect="plain">
                {{ row.role === 'admin' ? '管理员' : '成员' }}
              </el-tag>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <!-- 学生：多对多查询二，用户 -> 已报名活动 -->
      <el-tab-pane v-else label="我的报名">
        <el-table :data="myActivities" border stripe>
          <el-table-column prop="title" label="活动标题" />
          <el-table-column prop="clubName" label="发起社团" width="120" align="center" />
          <el-table-column prop="activityTime" label="活动时间" width="150" align="center" />
          <el-table-column prop="location" label="地点" width="130" align="center" />
          <el-table-column label="操作" width="120" align="center">
            <template #default="{ row }">
              <el-button link type="danger" @click="cancel(row)">取消报名</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>
    </el-tabs>
  </el-card>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../api/request'

const user = JSON.parse(localStorage.getItem('user') || 'null')
const isAdmin = computed(() => user && user.role === 'admin')

const activities = ref([])   // 管理员下拉框的活动列表
const activityId = ref(null) // 当前选中的活动 id
const signUsers = ref([])    // 查出来的报名用户列表
const myActivities = ref([]) // 学生自己报名的活动列表

/** 管理员：查询活动对应全部报名用户 */
async function loadSignUsers() {
  if (!activityId.value) {
    ElMessage.warning('请先选择活动')
    return
  }
  const { data } = await request.get('/sign/byActivity', { params: { activityId: activityId.value } })
  signUsers.value = data.data
}

/** 学生：查询自己报名的全部活动 */
async function loadMy() {
  const { data } = await request.get('/sign/my')
  myActivities.value = data.data
}

/** 学生：取消报名 */
async function cancel(row) {
  await ElMessageBox.confirm(`确定取消报名【${row.title}】吗？`, '提示', { type: 'warning' })
  await request.post('/sign/cancel', { activityId: row.id })
  ElMessage.success('已取消报名')
  loadMy()
}

onMounted(async () => {
  if (isAdmin.value) {
    // 下拉用：拉全部活动（拿大页数一次取完）
    const { data } = await request.get('/activity/page', { params: { pageNum: 1, pageSize: 100 } })
    activities.value = data.data.list
  } else {
    loadMy()
  }
})
</script>

<style scoped>
.filter {
  display: flex;
  gap: 10px;
  margin-bottom: 12px;
}
</style>
