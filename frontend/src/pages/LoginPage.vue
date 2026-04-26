<template>
  <div class="login-bg">
    <q-card class="login-card" flat>
      <div class="text-center q-mb-md">
        <q-icon name="account_balance" size="56px" color="primary" />
        <div class="text-h5 text-weight-bold q-mt-sm">非居民涉税报送系统</div>
        <div class="text-caption text-grey-7 q-mt-xs">Non-Resident Tax Reporting System</div>
      </div>

      <q-form @submit.prevent="onLogin" class="q-gutter-md">
        <q-input
          v-model="form.username"
          label="用户名"
          outlined
          dense
          autofocus
          lazy-rules
          :rules="[v => !!v || '请输入用户名']"
        >
          <template #prepend><q-icon name="person" /></template>
        </q-input>

        <q-input
          v-model="form.password"
          :type="showPwd ? 'text' : 'password'"
          label="密码"
          outlined
          dense
          lazy-rules
          :rules="[v => !!v || '请输入密码']"
        >
          <template #prepend><q-icon name="lock" /></template>
          <template #append>
            <q-icon
              :name="showPwd ? 'visibility' : 'visibility_off'"
              class="cursor-pointer"
              @click="showPwd = !showPwd"
            />
          </template>
        </q-input>

        <q-btn
          type="submit"
          color="primary"
          class="full-width"
          label="登 录"
          :loading="loading"
          unelevated
        />
        <div class="text-caption text-grey-7 text-center">
          默认账号：admin / admin123
        </div>
      </q-form>
    </q-card>
    <div class="login-footer">
      © {{ new Date().getFullYear() }} 非居民涉税报送系统
    </div>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useQuasar } from 'quasar'
import { authApi } from '@/api/modules'
import { useAuthStore } from '@/stores/auth'

const router = useRouter()
const route = useRoute()
const $q = useQuasar()
const auth = useAuthStore()

const form = reactive({ username: 'admin', password: 'admin123' })
const showPwd = ref(false)
const loading = ref(false)

const onLogin = async () => {
  loading.value = true
  try {
    const { data } = await authApi.login(form)
    auth.setAuth(data.token, {
      userId: data.userId,
      username: data.username,
      realName: data.realName,
      role: data.role
    })
    $q.notify({ type: 'positive', message: '登录成功' })
    router.replace(route.query.redirect || '/dashboard')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-bg {
  min-height: 100vh;
  background: linear-gradient(135deg, #1976D2 0%, #26A69A 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  flex-direction: column;
  padding: 16px;
}
.login-card {
  width: 100%;
  max-width: 400px;
  padding: 32px;
  border-radius: 12px;
  background: #fff;
  box-shadow: 0 12px 32px rgba(0, 0, 0, 0.18);
}
.login-footer {
  margin-top: 24px;
  color: rgba(255, 255, 255, 0.85);
  font-size: 12px;
}
</style>
