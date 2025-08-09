import { createRouter, createWebHistory } from 'vue-router'
import VotePage from './pages/VotePage.vue'
import AdminPage from './pages/AdminPage.vue'

const routes = [
  { path: '/', redirect: '/vote' },
  { path: '/vote', component: VotePage },
  { path: '/admin', component: AdminPage },
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})

export default router
