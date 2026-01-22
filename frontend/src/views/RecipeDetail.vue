<template>
  <div class="container">
    <div v-if="recipe" class="recipe-detail">
      <div class="recipe-header">
        <h1>{{ recipe.name }}</h1>
        <span class="points-badge">完成可获得 +{{ recipe.pointsReward }} 积分</span>
      </div>

      <div class="recipe-content card">
        <h2>📝 食谱描述</h2>
        <p>{{ recipe.description }}</p>

        <h2>👨‍🍳 制作步骤</h2>
        <div class="steps">
          <p style="white-space: pre-wrap;">{{ recipe.steps }}</p>
        </div>
      </div>

      <div class="complete-section card">
        <h2>🎯 完成挑战</h2>
        <p>上传你的成品图片来完成这道菜的挑战！</p>
        
        <input 
          v-model="imageUrl" 
          type="text" 
          placeholder="输入图片URL（实际项目中可以集成图片上传）"
        />
        
        <button 
          @click="handleComplete" 
          class="btn btn-success"
          :disabled="!imageUrl"
        >
          提交完成
        </button>

        <p v-if="message" :class="['message', messageType]">{{ message }}</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { getAllRecipes, completeRecipe } from '../api'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const recipe = ref(null)
const imageUrl = ref('')
const message = ref('')
const messageType = ref('')

const handleComplete = async () => {
  try {
    await completeRecipe(recipe.value.id, userStore.user.id, imageUrl.value)
    await userStore.refreshUser()
    
    message.value = `恭喜！你获得了 ${recipe.value.pointsReward} 积分！`
    messageType.value = 'success'
    
    setTimeout(() => {
      router.push('/profile')
    }, 2000)
  } catch (error) {
    message.value = '提交失败，请重试'
    messageType.value = 'error'
  }
}

onMounted(async () => {
  const response = await getAllRecipes()
  recipe.value = response.data.find(r => r.id === parseInt(route.params.id))
})
</script>

<style scoped>
.recipe-detail {
  max-width: 800px;
  margin: 0 auto;
}

.recipe-header {
  text-align: center;
  margin-bottom: 30px;
}

.recipe-header h1 {
  color: white;
  font-size: 36px;
  margin-bottom: 15px;
}

.points-badge {
  background: linear-gradient(135deg, #f59e0b, #f97316);
  color: white;
  padding: 8px 20px;
  border-radius: 25px;
  font-size: 16px;
  font-weight: bold;
  display: inline-block;
}

.recipe-content h2 {
  color: #667eea;
  margin: 25px 0 15px 0;
  font-size: 24px;
}

.recipe-content p {
  color: #333;
  line-height: 1.8;
  font-size: 16px;
}

.steps {
  background: #f9fafb;
  padding: 20px;
  border-radius: 8px;
  border-left: 4px solid #667eea;
}

.complete-section {
  margin-top: 30px;
  text-align: center;
}

.complete-section h2 {
  color: #667eea;
  margin-bottom: 15px;
}

.complete-section p {
  color: #666;
  margin-bottom: 20px;
}

.message {
  margin-top: 15px;
  padding: 12px;
  border-radius: 8px;
  font-weight: 500;
}

.message.success {
  background: #d1fae5;
  color: #065f46;
}

.message.error {
  background: #fee2e2;
  color: #991b1b;
}

button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}
</style>
