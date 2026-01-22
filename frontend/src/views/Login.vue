<template>
  <div class="login-page">
    <div class="login-card">
      <h1>🍳 食谱通关系统</h1>
      <p class="subtitle">开启你的美食之旅</p>

      <div class="tabs">
        <button 
          :class="['tab', { active: isLogin }]" 
          @click="isLogin = true"
        >
          登录
        </button>
        <button 
          :class="['tab', { active: !isLogin }]" 
          @click="isLogin = false"
        >
          注册
        </button>
      </div>

      <form @submit.prevent="handleSubmit">
        <input 
          v-model="username" 
          type="text" 
          placeholder="用户名" 
          required
        />
        <input 
          v-model="password" 
          type="password" 
          placeholder="密码" 
          required
        />
        
        <button type="submit" class="btn btn-primary btn-block">
          {{ isLogin ? '登录' : '注册' }}
        </button>
      </form>

      <p v-if="error" class="error">{{ error }}</p>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'

const router = useRouter()
const userStore = useUserStore()

const isLogin = ref(true)
const username = ref('')
const password = ref('')
const error = ref('')

const handleSubmit = async () => {
  error.value = ''
  
  const success = isLogin.value 
    ? await userStore.login(username.value, password.value)
    : await userStore.register(username.value, password.value)
  
  if (success) {
    router.push('/')
  } else {
    error.value = isLogin.value ? '登录失败，请检查用户名和密码' : '注册失败，用户名可能已存在'
  }
}
</script>

<style scoped>
.login-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  padding: 20px;
}

.login-card {
  background: white;
  border-radius: 16px;
  padding: 40px;
  width: 100%;
  max-width: 400px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
}

h1 {
  text-align: center;
  color: #667eea;
  margin-bottom: 10px;
}

.subtitle {
  text-align: center;
  color: #666;
  margin-bottom: 30px;
}

.tabs {
  display: flex;
  gap: 10px;
  margin-bottom: 30px;
}

.tab {
  flex: 1;
  padding: 12px;
  border: 2px solid #e5e7eb;
  background: white;
  border-radius: 8px;
  cursor: pointer;
  font-size: 16px;
  transition: all 0.3s;
}

.tab.active {
  background: #667eea;
  color: white;
  border-color: #667eea;
}

.btn-block {
  width: 100%;
  padding: 14px;
  font-size: 16px;
  margin-top: 10px;
}

.error {
  color: #ef4444;
  text-align: center;
  margin-top: 15px;
  font-size: 14px;
}
</style>
