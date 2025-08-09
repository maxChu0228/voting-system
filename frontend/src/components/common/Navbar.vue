<template>
  <nav class="fixed top-0 left-0 w-full bg-gray-800 text-white px-6 py-3 flex justify-between items-center shadow-md z-50">
    <div class="text-xl font-bold">
      <RouterLink to="/" class="hover:text-yellow-300">線上投票系統</RouterLink>
    </div>

    <div class="space-x-6">
      <RouterLink
        to="/vote"
        class="hover:text-yellow-300"
        :class="{ 'text-yellow-400 underline': $route.path === '/vote' }"
      >投票頁</RouterLink>

      <RouterLink
        to="/admin"
        class="hover:text-yellow-300"
        :class="{ 'text-yellow-400 underline': $route.path === '/admin' }"
      >管理頁</RouterLink>
    </div>
  </nav>
</template>

<script setup>
import { RouterLink, useRoute } from 'vue-router'
const $route = useRoute()
</script>
