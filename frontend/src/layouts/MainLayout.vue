<template>
  <q-layout view="hHh LpR fFf">
    <!-- 顶部标题 -->
    <q-header elevated class="bg-primary text-white">
      <q-toolbar>
        <q-btn flat dense round icon="menu" aria-label="菜单" @click="leftDrawerOpen = !leftDrawerOpen" />
        <q-toolbar-title class="text-weight-medium">
          非居民涉税报送系统
        </q-toolbar-title>

        <q-space />

        <q-btn-dropdown flat no-caps :label="auth.displayName">
          <template #label>
            <q-icon name="account_circle" class="q-mr-xs" />
            <span>{{ auth.displayName }}</span>
          </template>
          <q-list>
            <q-item clickable v-close-popup @click="onProfile">
              <q-item-section avatar><q-icon name="person" /></q-item-section>
              <q-item-section>个人信息</q-item-section>
            </q-item>
            <q-separator />
            <q-item clickable v-close-popup @click="onLogout">
              <q-item-section avatar><q-icon name="logout" /></q-item-section>
              <q-item-section>退出登录</q-item-section>
            </q-item>
          </q-list>
        </q-btn-dropdown>
      </q-toolbar>
    </q-header>

    <!-- 左侧菜单 -->
    <q-drawer
      v-model="leftDrawerOpen"
      show-if-above
      bordered
      :width="240"
      class="bg-grey-1"
    >
      <div class="q-pa-md text-center text-weight-bold text-primary">
        <q-icon name="account_balance" size="28px" />
        <div class="text-subtitle1 q-mt-sm">涉税报送平台</div>
      </div>
      <q-separator />
      <q-list padding>
        <template v-for="item in menuItems" :key="item.path">
          <q-item
            clickable
            v-ripple
            :to="item.path"
            active-class="bg-blue-1 text-primary text-weight-medium"
          >
            <q-item-section avatar>
              <q-icon :name="item.icon" />
            </q-item-section>
            <q-item-section>{{ item.title }}</q-item-section>
          </q-item>
        </template>
      </q-list>
    </q-drawer>

    <!-- 右侧内容 -->
    <q-page-container>
      <q-page padding>
        <router-view />
      </q-page>
    </q-page-container>

    <!-- 底部版权 -->
    <q-footer bordered class="bg-grey-2 text-grey-8">
      <div class="text-center q-py-sm" style="font-size: 12px;">
        © {{ new Date().getFullYear() }} 非居民涉税报送系统 · 基于 Spring Boot 3 + Vue 3 + Quasar 构建 · v1.0.0
      </div>
    </q-footer>
  </q-layout>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useQuasar } from 'quasar'
import { useAuthStore } from '@/stores/auth'
import { authApi } from '@/api/modules'

const leftDrawerOpen = ref(true)
const router = useRouter()
const $q = useQuasar()
const auth = useAuthStore()

const menuItems = computed(() => [
  { path: '/dashboard', title: '系统首页', icon: 'dashboard' },
  { path: '/individual', title: '个人税收居民声明', icon: 'person' },
  { path: '/institution', title: '机构税收居民声明', icon: 'business' },
  { path: '/controller', title: '控制人税收居民声明', icon: 'supervisor_account' },
  { path: '/financial-institution', title: '金融机构管理', icon: 'account_balance' },
  { path: '/financial-account', title: '金融账户管理', icon: 'credit_card' }
])

const onProfile = () => {
  $q.notify({ type: 'info', message: '个人信息：' + (auth.user?.username || '-') })
}

const onLogout = () => {
  $q.dialog({
    title: '退出确认',
    message: '确定要退出登录吗？',
    cancel: true,
    persistent: true
  }).onOk(async () => {
    try { await authApi.logout() } catch (e) { /* ignore */ }
    auth.clear()
    router.replace('/login')
  })
}
</script>
