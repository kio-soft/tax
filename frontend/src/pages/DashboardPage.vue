<template>
  <div class="page-container">
    <div class="text-h5 text-weight-bold q-mb-md">欢迎使用非居民涉税报送系统</div>
    <div class="row q-col-gutter-md">
      <div v-for="card in cards" :key="card.title" class="col-12 col-sm-6 col-md-4">
        <q-card class="q-pa-md" flat bordered>
          <div class="row items-center no-wrap">
            <q-icon :name="card.icon" :color="card.color" size="40px" />
            <div class="q-ml-md">
              <div class="text-subtitle2 text-grey-8">{{ card.title }}</div>
              <div class="text-h5 text-weight-bold">{{ card.value }}</div>
            </div>
          </div>
          <q-separator class="q-my-sm" />
          <q-btn flat dense color="primary" label="进入管理" :to="card.path" />
        </q-card>
      </div>
    </div>

    <q-card flat bordered class="q-mt-lg q-pa-md">
      <div class="text-subtitle1 text-weight-bold q-mb-sm">系统说明</div>
      <div class="text-body2 text-grey-8">
        本系统依据《非居民金融账户涉税信息尽职调查管理办法》设计，提供个人/机构/控制人税收居民身份声明的录入与管理功能，
        并支持金融机构和金融账户的台账管理，便于后续完成涉税信息的尽职调查与报送工作。
      </div>
    </q-card>
  </div>
</template>

<script setup>
import { onMounted, reactive } from 'vue'
import {
  individualApi, institutionApi, controllerApi,
  financialInstitutionApi, financialAccountApi
} from '@/api/modules'

const cards = reactive([
  { title: '个人税收居民', value: '-', icon: 'person', color: 'primary', path: '/individual', api: individualApi },
  { title: '机构税收居民', value: '-', icon: 'business', color: 'teal', path: '/institution', api: institutionApi },
  { title: '控制人声明', value: '-', icon: 'supervisor_account', color: 'purple', path: '/controller', api: controllerApi },
  { title: '金融机构', value: '-', icon: 'account_balance', color: 'orange', path: '/financial-institution', api: financialInstitutionApi },
  { title: '金融账户', value: '-', icon: 'credit_card', color: 'red', path: '/financial-account', api: financialAccountApi }
])

onMounted(async () => {
  for (const c of cards) {
    try {
      const { data } = await c.api.list({ page: 1, size: 1 })
      c.value = data.total
    } catch (e) {
      c.value = '-'
    }
  }
})
</script>
