<template>
  <nav class="navbar">
    <div class="container nav-content">
      <div class="nav-brand">
        <h2>🍳 食谱通关系统</h2>
      </div>
      
      <div class="nav-links">
        <router-link to="/" class="nav-link">首页</router-link>
        <router-link to="/recipes" class="nav-link">食谱列表</router-link>
        <router-link to="/create" class="nav-link">上传食谱</router-link>
        <router-link to="/profile" class="nav-link">个人中心</router-link>
      </div>

      <div class="user-info">
        <span class="level-badge">{{ userStore.user?.level }}</span>
        <span class="points">⭐ {{ userStore.user?.points }} 积分</span>
        <button @click="logout" class="btn btn-logout">退出</button>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { useUserStore } from '../stores/user'
import { useRouter } from 'vue-router'

const userStore = useUserStore()
const router = useRouter()

const logout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.navbar {
  background: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 15px 0;
  margin-bottom: 30px;
}

.nav-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.nav-brand h2 {
  color: #667eea;
  font-size: 24px;
}

.nav-links {
  display: flex;
  gap: 30px;
}

.nav-link {
  text-decoration: none;
  color: #333;
  font-weight: 500;
  transition: color 0.3s;
}

.nav-link:hover,
.nav-link.router-link-active {
  color: #667eea;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 15px;
}

.level-badge {
  background: linear-gradient(135deg, #667eea, #764ba2);
  color: white;
  padding: 5px 15px;
  border-radius: 20px;
  font-size: 14px;
  font-weight: bold;
}

.points {
  font-weight: 600;
  color: #f59e0b;
}

.btn-logout {
  background: #ef4444;
  color: white;
  padding: 8px 16px;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  font-size: 14px;
}

.btn-logout:hover {
  background: #dc2626;
}
</style>
