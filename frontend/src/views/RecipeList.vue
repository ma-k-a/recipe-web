<template>
  <div class="container">
    <div class="header">
      <h1>食谱列表</h1>
      <p>选择一个食谱开始挑战</p>
    </div>

    <div class="recipe-grid">
      <div 
        v-for="recipe in recipes" 
        :key="recipe.id" 
        class="recipe-card"
        @click="goToRecipe(recipe.id)"
      >
        <div class="recipe-header">
          <h3>{{ recipe.name }}</h3>
          <span class="points-badge">+{{ recipe.pointsReward }} 积分</span>
        </div>
        <p class="recipe-description">{{ recipe.description }}</p>
        <button class="btn btn-primary">查看详情</button>
      </div>
    </div>

    <div v-if="recipes.length === 0" class="empty-state">
      <p>暂无食谱，快去上传第一个吧！</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getAllRecipes } from '../api'

const router = useRouter()
const recipes = ref([])

const goToRecipe = (id) => {
  router.push(`/recipes/${id}`)
}

onMounted(async () => {
  const response = await getAllRecipes()
  recipes.value = response.data
})
</script>

<style scoped>
.header {
  text-align: center;
  margin-bottom: 40px;
}

.header h1 {
  color: white;
  font-size: 36px;
  margin-bottom: 10px;
}

.header p {
  color: rgba(255, 255, 255, 0.9);
  font-size: 18px;
}

.recipe-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 25px;
}

.recipe-card {
  background: white;
  border-radius: 12px;
  padding: 25px;
  cursor: pointer;
  transition: all 0.3s;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.recipe-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.15);
}

.recipe-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.recipe-header h3 {
  color: #333;
  font-size: 22px;
}

.points-badge {
  background: linear-gradient(135deg, #f59e0b, #f97316);
  color: white;
  padding: 5px 12px;
  border-radius: 20px;
  font-size: 14px;
  font-weight: bold;
}

.recipe-description {
  color: #666;
  line-height: 1.6;
  margin-bottom: 20px;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.empty-state {
  text-align: center;
  padding: 60px 20px;
  background: white;
  border-radius: 12px;
}

.empty-state p {
  color: #666;
  font-size: 18px;
}
</style>
