<template>
  <div id="app">
    <Navbar v-if="userStore.isLoggedIn" />
    <router-view />
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { useUserStore } from './stores/user'
import Navbar from './components/Navbar.vue'

const userStore = useUserStore()

onMounted(() => {
  userStore.refreshUser()
})
</script>
