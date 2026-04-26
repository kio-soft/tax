<template>
  <CrudPage
    title="金融机构管理"
    :api="financialInstitutionApi"
    :columns="columns"
    :default-form="defaultForm"
    :default-search="defaultSearch"
  >
    <template #search="{ params }">
      <q-input dense outlined v-model="params.institutionName" label="机构名称" clearable />
      <q-input dense outlined v-model="params.institutionCode" label="机构代码" clearable />
      <q-select
        dense outlined v-model="params.institutionType"
        :options="typeOptions"
        label="机构类型" clearable style="min-width: 200px"
      />
    </template>

    <template #form="{ form, mode }">
      <div class="form-grid">
        <q-input v-model="form.institutionName" label="金融机构名称 *" outlined dense
                 :rules="[v => !!v || '请输入机构名称']" class="col-span-2" />
        <q-input v-model="form.institutionCode" label="机构代码 *" outlined dense
                 :disable="mode === 'edit'"
                 :rules="[v => !!v || '请输入机构代码']" />
        <q-select v-model="form.institutionType" label="机构类型 *" outlined dense
                  :options="typeOptions"
                  :rules="[v => !!v || '请选择机构类型']" />
        <q-input v-model="form.contactPerson" label="联系人" outlined dense />
        <q-input v-model="form.contactPhone" label="联系电话" outlined dense />
        <q-toggle v-model="form.isValid" label="是否有效" />
      </div>
    </template>
  </CrudPage>
</template>

<script setup>
import CrudPage from '@/components/CrudPage.vue'
import { financialInstitutionApi } from '@/api/modules'

const typeOptions = ['商业银行', '证券公司', '保险公司', '信托公司', '基金公司', '其他']

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', headerStyle: 'width: 70px' },
  { name: 'institutionName', label: '机构名称', field: 'institutionName', align: 'left' },
  { name: 'institutionCode', label: '机构代码', field: 'institutionCode', align: 'left' },
  { name: 'institutionType', label: '机构类型', field: 'institutionType', align: 'left' },
  { name: 'contactPerson', label: '联系人', field: 'contactPerson', align: 'left' },
  { name: 'contactPhone', label: '联系电话', field: 'contactPhone', align: 'left' },
  { name: 'isValid', label: '有效', field: r => r.isValid ? '是' : '否', align: 'center', headerStyle: 'width: 70px' }
]

const defaultForm = {
  institutionName: '', institutionCode: '', institutionType: '',
  contactPerson: '', contactPhone: '', isValid: true
}
const defaultSearch = { institutionName: '', institutionCode: '', institutionType: '' }
</script>
