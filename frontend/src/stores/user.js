import { defineStore } from 'pinia'
import { login, register, getUser } from '../api'

export const useUserStore = defineStore('user', {
  state: () => ({
    user: null,
    isLoggedIn: false
  }),

  actions: {
    async login(username, password) {
      try {
        const response = await login(username, password)
        this.user = response.data
        this.isLoggedIn = true
        localStorage.setItem('userId', this.user.id)
        return true
      } catch (error) {
        console.error('登录失败:', error)
        return false
      }
    },

    async register(username, password) {
      try {
        const response = await register(username, password)
        this.user = response.data
        this.isLoggedIn = true
        localStorage.setItem('userId', this.user.id)
        return true
      } catch (error) {
        console.error('注册失败:', error)
        return false
      }
    },

    async refreshUser() {
      const userId = localStorage.getItem('userId')
      if (userId) {
        try {
          const response = await getUser(userId)
          this.user = response.data
          this.isLoggedIn = true
        } catch (error) {
          this.logout()
        }
      }
    },

    logout() {
      this.user = null
      this.isLoggedIn = false
      localStorage.removeItem('userId')
    }
  }
})
