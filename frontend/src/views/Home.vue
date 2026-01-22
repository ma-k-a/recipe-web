<template>
  <div class="container">
    <div class="welcome-section">
      <h1>欢迎回来，{{ userStore.user?.username }}！</h1>
      <p class="welcome-text">继续你的美食通关之旅</p>
    </div>

    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon">⭐</div>
        <div class="stat-info">
          <h3>{{ userStore.user?.points }}</h3>
          <p>总积分</p>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">🏆</div>
        <div class="stat-info">
          <h3>{{ userStore.user?.level }}</h3>
          <p>当前等级</p>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">📖</div>
        <div class="stat-info">
          <h3>{{ recipes.length }}</h3>
          <p>可用食谱</p>
        </div>
      </div>
    </div>

    <div class="level-progress">
      <h2>等级进度</h2>
      <div class="progress-bar">
        <div class="progress-fill" :style="{ width: progressPercent + '%' }"></div>
      </div>
      <p class="progress-text">{{ nextLevelText }}</p>
    </div>

    <div class="quick-actions">
      <h2>快速操作</h2>
      <div class="action-grid">
        <router-link to="/recipes" class="action-card">
          <span class="action-icon">📚</span>
          <h3>浏览食谱</h3>
          <p>查看所有可用食谱</p>
        </router-link>

        <router-link to="/create" class="action-card">
          <span class="action-icon">➕</span>
          <h3>上传食谱</h3>
          <p>分享你的美食创作</p>
        </router-link>

        <router-link to="/profile" class="action-card">
          <span class="action-icon">👤</span>
          <h3>个人中心</h3>
          <p>查看你的成就</p>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useUserStore } from '../stores/user'
import { getAllRecipes } from '../api'

const userStore = useUserStore()
const recipes = ref([])

const progressPercent = computed(() => {
  const points = userStore.user?.points || 0
  if (points >= 1000) return 100
  if (points >= 500) return ((points - 500) / 500) * 100
  if (points >= 100) return ((points - 100) / 400) * 100
  return (points / 100) * 100
})

const nextLevelText = computed(() => {
  const points = userStore.user?.points || 0
  if (points >= 1000) return '已达到最高等级！'
  if (points >= 500) return `距离 Master Chef 还需 ${1000 - points} 积分`
  if (points >= 100) return `距离 Chef 还需 ${500 - points} 积分`
  return `距离 Apprentice 还需 ${100 - points} 积分`
})

onMounted(async () => {
  const response = await getAllRecipes()
  recipes.value = response.data
})
</script>

<style scoped>
.welcome-section {
  text-align: center;
  margin-bottom: 40px;
}

.welcome-section h1 {
  color: white;
  font-size: 36px;
  margin-bottom: 10px;
}

.welcome-text {
  color: rgba(255, 255, 255, 0.9);
  font-size: 18px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 40px;
}

.stat-card {
  background: white;
  border-radius: 12px;
  padding: 25px;
  display: flex;
  align-items: center;
  gap: 20px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.stat-icon {
  font-size: 48px;
}

.stat-info h3 {
  font-size: 28px;
  color: #667eea;
  margin-bottom: 5px;
}

.stat-info p {
  color: #666;
  font-size: 14px;
}

.level-progress {
  background: white;
  border-radius: 12px;
  padding: 25px;
  margin-bottom: 40px;
}

.level-progress h2 {
  margin-bottom: 15px;
  color: #333;
}

.progress-bar {
  height: 30px;
  background: #e5e7eb;
  border-radius: 15px;
  overflow: hidden;
  margin-bottom: 10px;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #667eea, #764ba2);
  transition: width 0.5s ease;
}

.progress-text {
  color: #666;
  font-size: 14px;
}

.quick-actions {
  background: white;
  border-radius: 12px;
  padding: 25px;
}

.quick-actions h2 {
  margin-bottom: 20px;
  color: #333;
}

.action-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
}

.action-card {
  text-decoration: none;
  background: linear-gradient(135deg, #667eea, #764ba2);
  color: white;
  padding: 30px;
  border-radius: 12px;
  text-align: center;
  transition: transform 0.3s;
}

.action-card:hover {
  transform: translateY(-5px);
}

.action-icon {
  font-size: 48px;
  display: block;
  margin-bottom: 15px;
}

.action-card h3 {
  font-size: 20px;
  margin-bottom: 10px;
}

.action-card p {
  font-size: 14px;
  opacity: 0.9;
}
</style>
