<template>
  <el-card shadow="never">
    <template #header>
      <div class="toolbar">
        <span>社团信息管理</span>
        <div v-if="isAdmin" class="actions">
          <el-button type="primary" @click="openAdd">新增社团</el-button>
          <el-button type="danger" @click="batchDelete">批量删除</el-button>
        </div>
      </div>
    </template>

    <!-- 条件查询 + 表格 + 分页 -->
    <div class="filter">
      <el-input v-model="query.name" placeholder="按社团名称查询" clearable style="width: 220px" />
      <el-button type="primary" @click="load">查询</el-button>
    </div>

    <el-table ref="tableRef" :data="list" border stripe @selection-change="onSelect">
      <el-table-column v-if="isAdmin" type="selection" width="45" />
      <el-table-column prop="id" label="编号" width="80" align="center" />
      <el-table-column prop="name" label="社团名称" />
      <el-table-column prop="intro" label="社团简介" />
      <el-table-column prop="createTime" label="创建时间" width="150" align="center" />
      <el-table-column label="操作" width="220" align="center">
        <template #default="{ row }">
          <el-button link type="primary" @click="showMembers(row)">成员</el-button>
          <template v-if="isAdmin">
            <el-button link type="primary" @click="openEdit(row)">编辑</el-button>
            <el-button link type="danger" @click="deleteOne(row)">删除</el-button>
          </template>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pager" background layout="total, prev, pager, next"
                   :total="total" :page-size="query.pageSize"
                   :current-page="query.pageNum" @current-change="onPage" />

    <!-- 新增 / 编辑弹窗 -->
    <el-dialog v-model="saveVisible" :title="form.id ? '编辑社团' : '新增社团'" width="440px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="社团名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="社团简介">
          <el-input v-model="form.intro" type="textarea" :rows="3" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="saveVisible = false">取消</el-button>
        <el-button type="primary" @click="save">确定</el-button>
      </template>
    </el-dialog>

    <!-- 一对多：社团成员弹窗 -->
    <el-dialog v-model="membersVisible" :title="current ? `【${current.name}】成员列表` : ''" width="520px">
      <el-table :data="members" border>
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
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../api/request'

// 登录信息：存在浏览器 localStorage 里，用来判断身份
const user = JSON.parse(localStorage.getItem('user') || 'null')
// 是否管理员：决定页面显示管理员按钮还是学生视图
const isAdmin = computed(() => user && user.role === 'admin')

// 查询条件：社团名称 + 当前页码 + 每页条数
const query = reactive({ name: '', pageNum: 1, pageSize: 8 })
const list = ref([])      // 表格数据
const total = ref(0)      // 总条数（分页组件用）
const tableRef = ref()    // 表格引用（批量删除拿勾选行用）
const selected = ref([])  // 勾选中的社团 id

// 新增/编辑弹窗：form.id 为空表示新增，有值表示修改
const saveVisible = ref(false)
const form = reactive({ id: null, name: '', intro: '' })

// 成员弹窗：点"成员"按钮后查出来的社团和成员列表
const membersVisible = ref(false)
const current = ref(null)
const members = ref([])

/** 分页 + 条件查询 */
async function load() {
  const { data } = await request.get('/club/page', { params: query })
  list.value = data.data.list
  total.value = data.data.total
}

/** 表格勾选变化：把勾选行的 id 记下来，批量删除用 */
function onSelect(rows) {
  selected.value = rows.map((row) => row.id)
}

/** 翻页：改页码后重新查询 */
function onPage(page) {
  query.pageNum = page
  load()
}

/** 打开新增弹窗：先清空表单 */
function openAdd() {
  Object.assign(form, { id: null, name: '', intro: '' })
  saveVisible.value = true
}

/** 打开编辑弹窗：把当前行数据填进表单 */
function openEdit(row) {
  Object.assign(form, { id: row.id, name: row.name, intro: row.intro })
  saveVisible.value = true
}

/** 保存：id 为空后端走新增，否则走修改 */
async function save() {
  await request.post('/club/save', form)
  ElMessage.success('保存成功')
  saveVisible.value = false
  load()
}

/** 批量删除：勾选行 ids 一起提交 */
async function batchDelete() {
  if (selected.value.length === 0) {
    ElMessage.warning('请先勾选要删除的社团')
    return
  }
  await ElMessageBox.confirm(`确定删除选中的 ${selected.value.length} 个社团吗？`, '提示', { type: 'warning' })
  await request.post('/club/delete', { ids: selected.value })
  ElMessage.success('删除成功')
  load()
}

async function deleteOne(row) {
  await ElMessageBox.confirm(`确定删除【${row.name}】吗？`, '提示', { type: 'warning' })
  await request.post('/club/delete', { ids: [row.id] })
  ElMessage.success('删除成功')
  load()
}

/** 一对多查询：查社团并带出全部成员 */
async function showMembers(row) {
  const { data } = await request.get('/club/members', { params: { clubId: row.id } })
  current.value = data.data
  members.value = data.data.members || []
  membersVisible.value = true
}

onMounted(load)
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
