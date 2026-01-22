<template>
  <div class="container">
    <div class="create-page">
      <h1>上传新食谱</h1>
      <p class="subtitle">分享你的美食创作，帮助其他用户</p>

      <form @submit.prevent="handleSubmit" class="card">
        <div class="form-group">
          <label>食谱名称</label>
          <input 
            v-model="form.name" 
            type="text" 
            placeholder="例如：宫保鸡丁"
            required
          />
        </div>

        <div class="form-group">
          <label>食谱描述</label>
          <textarea 
            v-model="form.description" 
            rows="3"
            placeholder="简单介绍这道菜的特点..."
            required
          ></textarea>
        </div>

        <div class="form-group">
          <label>制作步骤</label>
          <textarea 
            v-model="form.steps" 
            rows="8"
            placeholder="详细描述制作步骤，每个步骤可以换行..."
            required
          ></textarea>
        </div>

        <div class="form-group">
          <label>完成奖励积分</label>
          <input 
            v-model.number="form.pointsReward" 
            type="number" 
            min="5"
            max="100"
            placeholder="建议 10-50 积分"
            required
          />
        </div>

        <button type="submit" class="btn btn-success btn-block">
          提交食谱
        </button>

        <p v-if="message" :class="['message', messageType]">{{ message }}</p>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { createRecipe } from '../api'

const router = useRouter()
const userStore = useUserStore()

const form = ref({
  name: '',
  description: '',
  steps: '',
  pointsReward: 10,
  creatorId: null,
  status: 'APPROVED'
})

const message = ref('')
const messageType = ref('')

const handleSubmit = async () => {
  try {
    form.value.creatorId = userStore.user.id
    await createRecipe(form.value)
    
    // 刷新用户信息以更新积分
    await userStore.refreshUser()
    
    message.value = '食谱上传成功！获得 10 积分奖励！'
    messageType.value = 'success'
    
    setTimeout(() => {
      router.push('/recipes')
    }, 1500)
  } catch (error) {
    message.value = '上传失败，请重试'
    messageType.value = 'error'
  }
}
</script>

<style scoped>
.create-page {
  max-width: 700px;
  margin: 0 auto;
}

.create-page h1 {
  color: white;
  text-align: center;
  font-size: 36px;
  margin-bottom: 10px;
}

.subtitle {
  color: rgba(255, 255, 255, 0.9);
  text-align: center;
  margin-bottom: 30px;
  font-size: 16px;
}

.form-group {
  margin-bottom: 20px;
}

.form-group label {
  display: block;
  color: #333;
  font-weight: 600;
  margin-bottom: 8px;
  font-size: 15px;
}

.btn-block {
  width: 100%;
  padding: 14px;
  font-size: 16px;
  margin-top: 10px;
}

.message {
  margin-top: 15px;
  padding: 12px;
  border-radius: 8px;
  text-align: center;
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
</style>
