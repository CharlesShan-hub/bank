<template>
  <el-card shadow="never">
    <template #header>
      <div class="toolbar">
        <span>社团活动发布</span>
        <el-button v-if="isAdmin" type="primary" @click="openAdd">发布活动</el-button>
      </div>
    </template>

    <!-- 条件筛选：社团下拉 + 标题模糊 -->
    <div class="filter">
      <el-select v-model="query.clubId" placeholder="全部社团" clearable style="width: 160px">
        <el-option v-for="club in clubs" :key="club.id" :label="club.name" :value="club.id" />
      </el-select>
      <el-input v-model="query.title" placeholder="按活动标题模糊查询" clearable style="width: 220px" />
      <el-button type="primary" @click="load">查询</el-button>
    </div>

    <el-table :data="list" border stripe>
      <el-table-column prop="id" label="编号" width="70" align="center" />
      <el-table-column prop="title" label="活动标题" />
      <el-table-column prop="clubName" label="发起社团" width="110" align="center" />
      <el-table-column prop="activityTime" label="活动时间" width="140" align="center" />
      <el-table-column prop="location" label="地点" width="120" align="center" />
      <el-table-column prop="status" label="状态" width="90" align="center">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ row.status === 1 ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="240" align="center">
        <template #default="{ row }">
          <template v-if="isAdmin">
            <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
            <el-button v-if="row.status === 1" link type="warning" @click="changeStatus(row, 0)">下架</el-button>
            <el-button v-else link type="success" @click="changeStatus(row, 1)">上架</el-button>
          </template>
          <template v-else>
            <el-button v-if="row.status === 1" link type="primary" @click="join(row)">报名</el-button>
          </template>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" background layout="total, prev, pager, next"
                   :total="total" :page-size="query.pageSize"
                   :current-page="query.pageNum" @current-change="onPage" />

    <!-- 发布 / 编辑弹窗 -->
    <el-dialog v-model="saveVisible" :title="form.id ? '编辑活动' : '发布活动'" width="480px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="发起社团">
          <el-select v-model="form.clubId" style="width: 100%">
            <el-option v-for="club in clubs" :key="club.id" :label="club.name" :value="club.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="活动标题">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="活动内容">
          <el-input v-model="form.content" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="活动时间">
          <el-date-picker v-model="form.activityTime" type="datetime"
                          format="YYYY-MM-DD HH:mm" value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
        <el-form-item label="活动地点">
          <el-input v-model="form.location" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="saveVisible = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../api/request'

const user = JSON.parse(localStorage.getItem('user') || 'null')
const isAdmin = computed(() => user && user.role === 'admin')

const clubs = ref([])
const query = reactive({ clubId: null, title: '', pageNum: 1, pageSize: 8 })
const list = ref([])
const total = ref(0)

const saveVisible = ref(false)
const form = reactive({ id: null, clubId: null, title: '', content: '', activityTime: '', location: '' })

/** 加载社团下拉数据 */
async function loadClubs() {
  const { data } = await request.get('/club/list')
  clubs.value = data.data
}

/** 分页 + 条件查询活动 */
async function load() {
  const { data } = await request.get('/activity/page', { params: query })
  list.value = data.data.list
  total.value = data.data.total
}

function onPage(page) {
  query.pageNum = page
  load()
}

function openAdd() {
  Object.assign(form, { id: null, clubId: clubs.value.length ? clubs.value[0].id : null,
                        title: '', content: '', activityTime: '', location: '' })
  saveVisible.value = true
}

function openEdit(row) {
  Object.assign(form, { id: row.id, clubId: row.clubId, title: row.title,
                        content: row.content, activityTime: row.activityTime, location: row.location })
  saveVisible.value = true
}

async function save() {
  await request.post('/activity/save', form)
  ElMessage.success('保存成功')
  saveVisible.value = false
  load()
}

/** 上架 / 下架 */
async function changeStatus(row, status) {
  await request.post('/activity/status', { id: row.id, status })
  ElMessage.success(status === 1 ? '已上架' : '已下架')
  load()
}

/** 学生报名 */
async function join(row) {
  await ElMessageBox.confirm(`确定报名【${row.title}】吗？`, '提示', { type: 'success' })
  await request.post('/sign/join', { activityId: row.id })
  ElMessage.success('报名成功')
}

onMounted(() => {
  loadClubs()
  load()
})
</script>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
}
.filter {
  display: flex;
  gap: 10px;
  margin-bottom: 12px;
}
.pager {
  margin-top: 12px;
  justify-content: flex-end;
}
</style>
