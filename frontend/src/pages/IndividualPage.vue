<template>
  <CrudPage
    title="个人税收居民身份声明"
    :api="individualApi"
    :columns="columns"
    :default-form="defaultForm"
    :default-search="defaultSearch"
  >
    <template #search="{ params }">
      <q-input dense outlined v-model="params.name" label="姓名" clearable />
      <q-input dense outlined v-model="params.idNumber" label="证件号码" clearable />
      <q-select
        dense outlined v-model="params.taxResidentType"
        :options="taxResidentOptions" emit-value map-options
        label="税收居民类型" clearable style="min-width: 200px"
      />
    </template>

    <template #form="{ form }">
      <div class="form-grid">
        <q-input v-model="form.name" label="姓名 *" outlined dense
                 :rules="[v => !!v || '请输入姓名']" />
        <q-select v-model="form.idType" label="证件类型 *" outlined dense
                  :options="idTypeOptions"
                  :rules="[v => !!v || '请选择证件类型']" />
        <q-input v-model="form.idNumber" label="证件号码 *" outlined dense
                 :rules="[v => !!v || '请输入证件号码']" />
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
                 mask="####-##-##" placeholder="2026-01-01"
                 :rules="[v => !!v || '请输入声明日期']">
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
import CrudPage from '@/components/CrudPage.vue'
import { individualApi } from '@/api/modules'

const idTypeOptions = ['居民身份证', '护照', '港澳台居民居住证', '其他']
const taxResidentOptions = [
  { label: '中国税收居民', value: '中国税收居民' },
  { label: '非居民', value: '非居民' },
  { label: '中国税收居民同时为其他国家（地区）税收居民', value: '中国税收居民同时为其他国家（地区）税收居民' }
]

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', sortable: true, headerStyle: 'width: 70px' },
  { name: 'name', label: '姓名', field: 'name', align: 'left' },
  { name: 'idType', label: '证件类型', field: 'idType', align: 'left' },
  { name: 'idNumber', label: '证件号码', field: 'idNumber', align: 'left' },
  { name: 'taxResidentType', label: '税收居民类型', field: 'taxResidentType', align: 'left' },
  { name: 'residentCountries', label: '居民国家', field: 'residentCountries', align: 'left' },
  { name: 'declarationDate', label: '声明日期', field: 'declarationDate', align: 'center', headerStyle: 'width: 120px' },
  { name: 'isValid', label: '有效', field: r => r.isValid ? '是' : '否', align: 'center', headerStyle: 'width: 70px' }
]

const defaultForm = {
  name: '', idType: '', idNumber: '',
  taxResidentType: '中国税收居民',
  residentCountries: '', taxpayerIdentificationNumber: '',
  currentAddressCountry: '', currentAddressProvince: '', currentAddressCity: '',
  birthPlaceCountry: '', birthPlaceProvince: '', birthPlaceCity: '',
  declarationDate: '', isValid: true
}
const defaultSearch = { name: '', idNumber: '', taxResidentType: '' }
</script>
