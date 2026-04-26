<template>
  <CrudPage
    title="金融账户管理"
    :api="financialAccountApi"
    :columns="columns"
    :default-form="defaultForm"
    :default-search="defaultSearch"
  >
    <template #search="{ params }">
      <q-input dense outlined v-model="params.accountNumber" label="账户号码" clearable />
      <q-select dense outlined v-model="params.accountType"
                :options="accountTypeOptions" label="账户类型"
                clearable style="min-width: 180px" />
      <q-select dense outlined v-model="params.accountHolderType"
                :options="holderTypeOptions" emit-value map-options
                label="持有人类型" clearable style="min-width: 180px" />
      <q-select dense outlined v-model="params.financialInstitutionId"
                :options="institutionOptions" emit-value map-options
                label="开户机构" clearable style="min-width: 220px" />
    </template>

    <template #form="{ form, mode }">
      <div class="form-grid">
        <q-input v-model="form.accountNumber" label="账户号码 *" outlined dense
                 :disable="mode === 'edit'"
                 :rules="[v => !!v || '请输入账户号码']" />
        <q-select v-model="form.accountType" label="账户类型 *" outlined dense
                  :options="accountTypeOptions"
                  :rules="[v => !!v || '请选择账户类型']" />
        <q-select v-model="form.financialInstitutionId" label="开户金融机构" outlined dense
                  :options="institutionOptions" emit-value map-options />
        <q-select v-model="form.accountHolderType" label="持有人类型 *" outlined dense
                  :options="holderTypeOptions" emit-value map-options
                  :rules="[v => !!v || '请选择持有人类型']" />
        <q-input v-model.number="form.accountHolderId" label="持有人ID" outlined dense type="number"
                 hint="个人/机构税收居民表中的ID" />
        <q-input v-model.number="form.accountBalance" label="账户余额" outlined dense type="number" />
        <q-input v-model="form.openingDate" label="开户日期 *" outlined dense
                 mask="####-##-##" :rules="[v => !!v || '请输入开户日期']">
          <template #append>
            <q-icon name="event" class="cursor-pointer">
              <q-popup-proxy cover transition-show="scale" transition-hide="scale">
                <q-date v-model="form.openingDate" mask="YYYY-MM-DD">
                  <div class="row items-center justify-end">
                    <q-btn v-close-popup label="确定" color="primary" flat />
                  </div>
                </q-date>
              </q-popup-proxy>
            </q-icon>
          </template>
        </q-input>
        <q-toggle v-model="form.isActive" label="账户是否活跃" />
      </div>
    </template>
  </CrudPage>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import CrudPage from '@/components/CrudPage.vue'
import { financialAccountApi, financialInstitutionApi } from '@/api/modules'

const accountTypeOptions = ['活期存款', '定期存款', '对公账户', '证券账户', '基金账户', '保险账户', '其他']
const holderTypeOptions = [
  { label: '个人', value: '个人' },
  { label: '机构', value: '机构' }
]

const institutionOptions = ref([])

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', headerStyle: 'width: 70px' },
  { name: 'accountNumber', label: '账户号码', field: 'accountNumber', align: 'left' },
  { name: 'accountType', label: '账户类型', field: 'accountType', align: 'left' },
  { name: 'institution', label: '开户机构', field: r => formatInstitution(r.financialInstitutionId), align: 'left' },
  { name: 'accountHolderType', label: '持有人类型', field: 'accountHolderType', align: 'center' },
  { name: 'accountHolderId', label: '持有人ID', field: 'accountHolderId', align: 'right' },
  { name: 'accountBalance', label: '账户余额', field: r => Number(r.accountBalance || 0).toFixed(2), align: 'right' },
  { name: 'openingDate', label: '开户日期', field: 'openingDate', align: 'center', headerStyle: 'width: 120px' },
  { name: 'isActive', label: '活跃', field: r => r.isActive ? '是' : '否', align: 'center', headerStyle: 'width: 70px' }
]

const formatInstitution = (id) => {
  if (!id) return '-'
  const o = institutionOptions.value.find(x => x.value === id)
  return o?.label || `#${id}`
}

const defaultForm = {
  accountNumber: '', accountType: '',
  financialInstitutionId: null,
  accountHolderType: '个人', accountHolderId: null,
  accountBalance: 0, openingDate: '', isActive: true
}
const defaultSearch = { accountNumber: '', accountType: '', accountHolderType: '', financialInstitutionId: null }

onMounted(async () => {
  try {
    const { data } = await financialInstitutionApi.all()
    institutionOptions.value = data.map(x => ({ label: x.institutionName, value: x.id }))
  } catch (e) { /* ignore */ }
})
</script>
