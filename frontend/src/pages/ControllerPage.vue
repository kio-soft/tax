<template>
  <CrudPage
    ref="crudRef"
    title="控制人税收居民身份声明"
    :api="controllerApi"
    :columns="columns"
    :default-form="defaultForm"
    :default-search="defaultSearch"
  >
    <template #search="{ params }">
      <q-input dense outlined v-model="params.name" label="姓名" clearable />
      <q-select
        dense outlined v-model="params.institutionId"
        :options="institutionOptions" emit-value map-options
        label="所属机构" clearable style="min-width: 240px"
      />
      <q-select
        dense outlined v-model="params.taxResidentType"
        :options="taxResidentOptions" emit-value map-options
        label="税收居民类型" clearable style="min-width: 200px"
      />
    </template>

    <template #form="{ form }">
      <div class="form-grid">
        <q-select v-model="form.institutionId" label="所属机构" outlined dense
                  :options="institutionOptions" emit-value map-options class="col-span-2" />
        <q-input v-model="form.name" label="姓名 *" outlined dense
                 :rules="[v => !!v || '请输入姓名']" />
        <q-select v-model="form.idType" label="证件类型 *" outlined dense
                  :options="idTypeOptions"
                  :rules="[v => !!v || '请选择证件类型']" />
        <q-input v-model="form.idNumber" label="证件号码 *" outlined dense
                 :rules="[v => !!v || '请输入证件号码']" />
        <q-select v-model="form.controlType" label="控制类型 *" outlined dense
                  :options="controlTypeOptions"
                  :rules="[v => !!v || '请选择控制类型']" />
        <q-input v-model.number="form.controlPercentage" label="控制比例(%)" outlined dense type="number" />
        <q-select v-model="form.taxResidentType" label="税收居民类型 *" outlined dense
                  :options="taxResidentOptions" emit-value map-options
                  :rules="[v => !!v || '请选择税收居民类型']" />
        <q-input v-model="form.residentCountries" label="税收居民国家（地区）" outlined dense />
        <q-input v-model="form.taxpayerIdentificationNumber" label="纳税人识别号" outlined dense />
        <q-input v-model="form.currentAddressCountry" label="现居地址 - 国家" outlined dense />
        <q-input v-model="form.currentAddressProvince" label="现居地址 - 省" outlined dense />
        <q-input v-model="form.currentAddressCity" label="现居地址 - 市" outlined dense />
        <q-input v-model="form.birthPlaceCountry" label="出生地 - 国家" outlined dense />
        <q-input v-model="form.birthPlaceProvince" label="出生地 - 省" outlined dense />
        <q-input v-model="form.birthPlaceCity" label="出生地 - 市" outlined dense />
        <q-input v-model="form.declarationDate" label="声明日期 *" outlined dense
                 mask="####-##-##" :rules="[v => !!v || '请输入声明日期']">
          <template #append>
            <q-icon name="event" class="cursor-pointer">
              <q-popup-proxy cover transition-show="scale" transition-hide="scale">
                <q-date v-model="form.declarationDate" mask="YYYY-MM-DD">
                  <div class="row items-center justify-end">
                    <q-btn v-close-popup label="确定" color="primary" flat />
                  </div>
                </q-date>
              </q-popup-proxy>
            </q-icon>
          </template>
        </q-input>
        <q-toggle v-model="form.isValid" label="是否有效" />
      </div>
    </template>
  </CrudPage>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import CrudPage from '@/components/CrudPage.vue'
import { controllerApi, institutionApi } from '@/api/modules'

const idTypeOptions = ['居民身份证', '护照', '港澳台居民居住证', '其他']
const controlTypeOptions = ['股权控制', '其他方式控制', '高级管理人员']
const taxResidentOptions = [
  { label: '中国税收居民', value: '中国税收居民' },
  { label: '非居民', value: '非居民' },
  { label: '中国税收居民同时为其他国家（地区）税收居民', value: '中国税收居民同时为其他国家（地区）税收居民' }
]

const institutionOptions = ref([])
const crudRef = ref(null)

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', headerStyle: 'width: 70px' },
  { name: 'institutionId', label: '所属机构', field: r => formatInstitution(r.institutionId), align: 'left' },
  { name: 'name', label: '姓名', field: 'name', align: 'left' },
  { name: 'idType', label: '证件类型', field: 'idType', align: 'left' },
  { name: 'idNumber', label: '证件号码', field: 'idNumber', align: 'left' },
  { name: 'controlType', label: '控制类型', field: 'controlType', align: 'left' },
  { name: 'controlPercentage', label: '控制比例(%)', field: 'controlPercentage', align: 'right', headerStyle: 'width: 120px' },
  { name: 'taxResidentType', label: '税收居民类型', field: 'taxResidentType', align: 'left' },
  { name: 'declarationDate', label: '声明日期', field: 'declarationDate', align: 'center', headerStyle: 'width: 120px' }
]

const formatInstitution = (id) => {
  if (!id) return '-'
  const o = institutionOptions.value.find(x => x.value === id)
  return o?.label || `#${id}`
}

const defaultForm = {
  institutionId: null,
  name: '', idType: '', idNumber: '',
  controlType: '股权控制', controlPercentage: null,
  taxResidentType: '中国税收居民',
  residentCountries: '', taxpayerIdentificationNumber: '',
  currentAddressCountry: '', currentAddressProvince: '', currentAddressCity: '',
  birthPlaceCountry: '', birthPlaceProvince: '', birthPlaceCity: '',
  declarationDate: '', isValid: true
}
const defaultSearch = { name: '', institutionId: null, taxResidentType: '' }

onMounted(async () => {
  try {
    const { data } = await institutionApi.all()
    institutionOptions.value = data.map(x => ({ label: x.institutionName, value: x.id }))
  } catch (e) { /* ignore */ }
})
</script>
