<template>
  <div class="container">
    <div class="profile-page">
      <div class="profile-header card">
        <div class="avatar">{{ userStore.user?.username?.charAt(0).toUpperCase() }}</div>
        <div class="user-info">
          <h1>{{ userStore.user?.username }}</h1>
          <p class="level">{{ userStore.user?.level }}</p>
        </div>
      </div>

      <div class="stats-section card">
        <h2>📊 我的统计</h2>
        <div class="stats-grid">
          <div class="stat-item">
            <div class="stat-value">{{ userStore.user?.points }}</div>
            <div class="stat-label">总积分</div>
          </div>
          <div class="stat-item">
            <div class="stat-value">{{ userStore.user?.level }}</div>
            <div class="stat-label">当前等级</div>
          </div>
        </div>
      </div>

      <div class="level-system card">
        <h2>🏆 等级系统</h2>
        <div class="level-list">
          <div :class="['level-item', { active: userStore.user?.level === 'Novice' }]">
            <span class="level-icon">🌱</span>
            <div class="level-details">
              <h3>Novice (新手)</h3>
              <p>0 - 99 积分</p>
            </div>
          </div>
          
          <div :class="['level-item', { active: userStore.user?.level === 'Apprentice' }]">
            <span class="level-icon">👨‍🍳</span>
            <div class="level-details">
              <h3>Apprentice (学徒)</h3>
              <p>100 - 499 积分</p>
            </div>
          </div>
          
          <div :class="['level-item', { active: userStore.user?.level === 'Chef' }]">
            <span class="level-icon">🍳</span>
            <div class="level-details">
              <h3>Chef (厨师)</h3>
              <p>500 - 999 积分</p>
            </div>
          </div>
          
          <div :class="['level-item', { active: userStore.user?.level === 'Master Chef' }]">
            <span class="level-icon">⭐</span>
            <div class="level-details">
              <h3>Master Chef (大师)</h3>
              <p>1000+ 积分</p>
            </div>
          </div>
        </div>
      </div>

      <div class="tips card">
        <h2>💡 获取积分的方式</h2>
        <ul>
          <li>完成食谱挑战，上传成品图片</li>
          <li>上传新的食谱供其他用户学习</li>
          <li>其他用户完成你上传的食谱也能获得积分</li>
        </ul>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useUserStore } from '../stores/user'

const userStore = useUserStore()
</script>

<style scoped>
.profile-page {
  max-width: 800px;
  margin: 0 auto;
}

.profile-header {
  display: flex;
  align-items: center;
  gap: 30px;
  margin-bottom: 30px;
}

.avatar {
  width: 100px;
  height: 100px;
  border-radius: 50%;
  background: linear-gradient(135deg, #667eea, #764ba2);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 48px;
  font-weight: bold;
}

.user-info h1 {
  color: #333;
  font-size: 32px;
  margin-bottom: 10px;
}

.level {
  background: linear-gradient(135deg, #667eea, #764ba2);
  color: white;
  padding: 8px 20px;
  border-radius: 20px;
  display: inline-block;
  font-weight: bold;
}

.stats-section h2 {
  color: #333;
  margin-bottom: 20px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.stat-item {
  text-align: center;
  padding: 20px;
  background: #f9fafb;
  border-radius: 8px;
}

.stat-value {
  font-size: 36px;
  font-weight: bold;
  color: #667eea;
  margin-bottom: 8px;
}

.stat-label {
  color: #666;
  font-size: 14px;
}

.level-system h2 {
  color: #333;
  margin-bottom: 20px;
}

.level-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.level-item {
  display: flex;
  align-items: center;
  gap: 20px;
  padding: 20px;
  background: #f9fafb;
  border-radius: 8px;
  border: 2px solid transparent;
  transition: all 0.3s;
}

.level-item.active {
  background: linear-gradient(135deg, rgba(102, 126, 234, 0.1), rgba(118, 75, 162, 0.1));
  border-color: #667eea;
}

.level-icon {
  font-size: 36px;
}

.level-details h3 {
  color: #333;
  margin-bottom: 5px;
}

.level-details p {
  color: #666;
  font-size: 14px;
}

.tips h2 {
  color: #333;
  margin-bottom: 15px;
}

.tips ul {
  list-style: none;
  padding: 0;
}

.tips li {
  padding: 12px 0;
  color: #666;
  border-bottom: 1px solid #e5e7eb;
  padding-left: 25px;
  position: relative;
}

.tips li:before {
  content: "✓";
  position: absolute;
  left: 0;
  color: #48bb78;
  font-weight: bold;
}

.tips li:last-child {
  border-bottom: none;
}
</style>
