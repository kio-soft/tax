<template>
  <CrudPage
    title="机构税收居民身份声明"
    :api="institutionApi"
    :columns="columns"
    :default-form="defaultForm"
    :default-search="defaultSearch"
  >
    <template #search="{ params }">
      <q-input dense outlined v-model="params.institutionName" label="机构名称" clearable />
      <q-input dense outlined v-model="params.registrationNumber" label="注册号码" clearable />
      <q-select
        dense outlined v-model="params.taxResidentType"
        :options="taxResidentOptions" emit-value map-options
        label="税收居民类型" clearable style="min-width: 200px"
      />
    </template>

    <template #form="{ form }">
      <div class="form-grid">
        <q-input v-model="form.institutionName" label="机构名称 *" outlined dense
                 :rules="[v => !!v || '请输入机构名称']" class="col-span-2" />
        <q-select v-model="form.institutionType" label="机构类型 *" outlined dense
                  :options="institutionTypeOptions"
                  :rules="[v => !!v || '请选择机构类型']" />
        <q-input v-model="form.registrationNumber" label="注册号码 *" outlined dense
                 :rules="[v => !!v || '请输入注册号码']" />
        <q-select v-model="form.taxResidentType" label="税收居民类型 *" outlined dense
                  :options="taxResidentOptions" emit-value map-options
                  :rules="[v => !!v || '请选择税收居民类型']" />
        <q-input v-model="form.residentCountries" label="税收居民国家（地区）" outlined dense />
        <q-input v-model="form.taxpayerIdentificationNumber" label="纳税人识别号" outlined dense />
        <q-input v-model="form.institutionAddressCountry" label="机构地址 - 国家" outlined dense />
        <q-input v-model="form.institutionAddressProvince" label="机构地址 - 省" outlined dense />
        <q-input v-model="form.institutionAddressCity" label="机构地址 - 市" outlined dense />
        <q-toggle v-model="form.isPassiveNfe" label="是否为消极非金融机构" />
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
        <q-input v-model="form.authorizerName" label="授权人姓名 *" outlined dense
                 :rules="[v => !!v || '请输入授权人姓名']" />
        <q-input v-model="form.authorizerPosition" label="授权人职位 *" outlined dense
                 :rules="[v => !!v || '请输入授权人职位']" />
        <q-toggle v-model="form.isValid" label="是否有效" />
      </div>
    </template>
  </CrudPage>
</template>

<script setup>
import CrudPage from '@/components/CrudPage.vue'
import { institutionApi } from '@/api/modules'

const institutionTypeOptions = ['有限责任公司', '股份有限公司', '外商投资企业', '合伙企业', '个体工商户', '事业单位', '社会团体', '外国公司', '其他']
const taxResidentOptions = [
  { label: '中国税收居民', value: '中国税收居民' },
  { label: '非居民', value: '非居民' },
  { label: '中国税收居民同时为其他国家（地区）税收居民', value: '中国税收居民同时为其他国家（地区）税收居民' }
]

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', headerStyle: 'width: 70px' },
  { name: 'institutionName', label: '机构名称', field: 'institutionName', align: 'left' },
  { name: 'institutionType', label: '机构类型', field: 'institutionType', align: 'left' },
  { name: 'registrationNumber', label: '注册号码', field: 'registrationNumber', align: 'left' },
  { name: 'taxResidentType', label: '税收居民类型', field: 'taxResidentType', align: 'left' },
  { name: 'isPassiveNfe', label: '消极NFE', field: r => r.isPassiveNfe ? '是' : '否', align: 'center', headerStyle: 'width: 80px' },
  { name: 'authorizerName', label: '授权人', field: 'authorizerName', align: 'left' },
  { name: 'declarationDate', label: '声明日期', field: 'declarationDate', align: 'center', headerStyle: 'width: 120px' }
]

const defaultForm = {
  institutionName: '', institutionType: '', registrationNumber: '',
  taxResidentType: '中国税收居民',
  residentCountries: '', taxpayerIdentificationNumber: '',
  institutionAddressCountry: '', institutionAddressProvince: '', institutionAddressCity: '',
  isPassiveNfe: false, declarationDate: '',
  authorizerName: '', authorizerPosition: '', isValid: true
}
const defaultSearch = { institutionName: '', registrationNumber: '', taxResidentType: '' }
</script>
