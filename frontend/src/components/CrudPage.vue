<template>
  <div class="page-container">
    <div class="row items-center q-mb-md">
      <div class="text-h6 text-weight-bold">{{ title }}</div>
      <q-space />
      <q-btn color="primary" icon="add" label="新增" @click="openCreate" />
    </div>

    <q-card flat bordered class="q-pa-md">
      <!-- 搜索区 -->
      <div class="search-bar">
        <slot name="search" :params="searchParams" />
        <div class="row q-gutter-sm">
          <q-btn color="primary" icon="search" label="查询" @click="loadPage(1)" />
          <q-btn flat icon="refresh" label="重置" @click="onReset" />
        </div>
      </div>

      <!-- 表格 -->
      <q-table
        :rows="rows"
        :columns="tableColumns"
        row-key="id"
        v-model:pagination="pagination"
        :loading="loading"
        flat
        bordered
        :rows-per-page-options="[10, 20, 50]"
        @request="onRequest"
      >
        <template #body-cell-actions="props">
          <q-td :props="props">
            <q-btn flat dense color="primary" icon="edit" @click="openEdit(props.row)">
              <q-tooltip>编辑</q-tooltip>
            </q-btn>
            <q-btn flat dense color="negative" icon="delete" @click="onDelete(props.row)">
              <q-tooltip>删除</q-tooltip>
            </q-btn>
          </q-td>
        </template>
        <template v-for="(_, slot) in $slots" :key="slot" #[slot]="scope">
          <slot :name="slot" v-bind="scope" />
        </template>
      </q-table>
    </q-card>

    <!-- 表单对话框 -->
    <q-dialog v-model="formVisible" persistent>
      <q-card style="min-width: 720px; max-width: 95vw;">
        <q-card-section class="row items-center bg-primary text-white">
          <div class="text-subtitle1">{{ formMode === 'create' ? '新增' : '编辑' }}{{ title }}</div>
          <q-space />
          <q-btn flat round dense icon="close" v-close-popup />
        </q-card-section>
        <q-card-section>
          <q-form ref="formRef" @submit.prevent="onSubmit">
            <slot name="form" :form="formData" :mode="formMode" />
          </q-form>
        </q-card-section>
        <q-card-actions align="right" class="bg-grey-2">
          <q-btn flat label="取消" v-close-popup />
          <q-btn color="primary" label="保存" :loading="saving" @click="onSubmit" />
        </q-card-actions>
      </q-card>
    </q-dialog>
  </div>
</template>

<script setup>
import { reactive, ref, onMounted, computed } from 'vue'
import { useQuasar } from 'quasar'

const props = defineProps({
  title: { type: String, required: true },
  api: { type: Object, required: true },
  columns: { type: Array, required: true },
  defaultForm: { type: Object, default: () => ({}) },
  defaultSearch: { type: Object, default: () => ({}) }
})

const $q = useQuasar()
const rows = ref([])
const loading = ref(false)
const saving = ref(false)
const formVisible = ref(false)
const formMode = ref('create')
const formRef = ref(null)
const formData = reactive({ ...props.defaultForm })
const searchParams = reactive({ ...props.defaultSearch })

const pagination = ref({
  sortBy: 'id',
  descending: true,
  page: 1,
  rowsPerPage: 10,
  rowsNumber: 0
})

const tableColumns = computed(() => [
  ...props.columns,
  { name: 'actions', label: '操作', align: 'center', field: 'id', headerStyle: 'width: 140px' }
])

const loadPage = async (page) => {
  loading.value = true
  try {
    pagination.value.page = page
    const { data } = await props.api.list({
      page,
      size: pagination.value.rowsPerPage,
      ...searchParams
    })
    rows.value = data.records
    pagination.value.rowsNumber = data.total
  } finally {
    loading.value = false
  }
}

const onRequest = async (req) => {
  pagination.value.rowsPerPage = req.pagination.rowsPerPage
  await loadPage(req.pagination.page)
}

const onReset = () => {
  Object.keys(searchParams).forEach(k => { searchParams[k] = props.defaultSearch[k] ?? '' })
  loadPage(1)
}

const openCreate = () => {
  Object.keys(formData).forEach(k => delete formData[k])
  Object.assign(formData, JSON.parse(JSON.stringify(props.defaultForm)))
  formMode.value = 'create'
  formVisible.value = true
}

const openEdit = (row) => {
  Object.keys(formData).forEach(k => delete formData[k])
  Object.assign(formData, JSON.parse(JSON.stringify(row)))
  formMode.value = 'edit'
  formVisible.value = true
}

const onSubmit = async () => {
  if (formRef.value) {
    const ok = await formRef.value.validate()
    if (!ok) return
  }
  saving.value = true
  try {
    if (formMode.value === 'create') {
      await props.api.create(formData)
      $q.notify({ type: 'positive', message: '新增成功' })
    } else {
      await props.api.update(formData.id, formData)
      $q.notify({ type: 'positive', message: '更新成功' })
    }
    formVisible.value = false
    await loadPage(pagination.value.page)
  } finally {
    saving.value = false
  }
}

const onDelete = (row) => {
  $q.dialog({
    title: '删除确认',
    message: '确定要删除该记录吗？此操作不可撤销。',
    cancel: true,
    persistent: true
  }).onOk(async () => {
    await props.api.remove(row.id)
    $q.notify({ type: 'positive', message: '删除成功' })
    await loadPage(pagination.value.page)
  })
}

onMounted(() => loadPage(1))

defineExpose({ loadPage })
</script>
