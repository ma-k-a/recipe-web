import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 用户相关
export const login = (username, password) => 
  api.post('/users/login', { username, password })

export const register = (username, password) => 
  api.post('/users/register', { username, password })

export const getUser = (id) => 
  api.get(`/users/${id}`)

// 食谱相关
export const getAllRecipes = () => 
  api.get('/recipes')

export const createRecipe = (recipe) => 
  api.post('/recipes', recipe)

export const completeRecipe = (recipeId, userId, imageUrl) => 
  api.post(`/recipes/${recipeId}/complete`, { userId, imageUrl })

export default api
