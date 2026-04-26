import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '@/stores/auth'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/pages/LoginPage.vue'),
    meta: { public: true, title: '登录' }
  },
  {
    path: '/',
    component: () => import('@/layouts/MainLayout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/pages/DashboardPage.vue'),
        meta: { title: '系统首页', icon: 'dashboard' }
      },
      {
        path: 'individual',
        name: 'Individual',
        component: () => import('@/pages/IndividualPage.vue'),
        meta: { title: '个人税收居民身份声明', icon: 'person' }
      },
      {
        path: 'institution',
        name: 'Institution',
        component: () => import('@/pages/InstitutionPage.vue'),
        meta: { title: '机构税收居民身份声明', icon: 'business' }
      },
      {
        path: 'controller',
        name: 'Controller',
        component: () => import('@/pages/ControllerPage.vue'),
        meta: { title: '控制人税收居民身份声明', icon: 'supervisor_account' }
      },
      {
        path: 'financial-institution',
        name: 'FinancialInstitution',
        component: () => import('@/pages/FinancialInstitutionPage.vue'),
        meta: { title: '金融机构管理', icon: 'account_balance' }
      },
      {
        path: 'financial-account',
        name: 'FinancialAccount',
        component: () => import('@/pages/FinancialAccountPage.vue'),
        meta: { title: '金融账户管理', icon: 'credit_card' }
      }
    ]
  },
  { path: '/:pathMatch(.*)*', redirect: '/dashboard' }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, _from, next) => {
  const auth = useAuthStore()
  document.title = (to.meta?.title ? to.meta.title + ' - ' : '') + '非居民涉税报送系统'
  if (to.meta?.public) return next()
  if (!auth.isLoggedIn) return next({ path: '/login', query: { redirect: to.fullPath } })
  next()
})

export default router
