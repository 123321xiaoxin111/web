<template>
  <div class="front-layout">
    <header class="top-header">
      <div class="header-inner">
        <router-link to="/" class="logo">数码商城</router-link>

        <nav class="nav">
          <router-link to="/">首页</router-link>
          <router-link to="/cart">购物车</router-link>
          <router-link to="/orders">我的订单</router-link>
          <router-link to="/user">个人中心</router-link>
        </nav>

        <div class="user-area">
          <template v-if="token">
            <span>你好，{{ userInfo?.username || '用户' }}</span>
            <button @click="handleLogout">退出</button>
          </template>
          <template v-else>
            <router-link to="/login">登录</router-link>
            <router-link to="/register">注册</router-link>
          </template>
        </div>
      </div>
    </header>

    <main class="main-content">
      <router-view />
    </main>

    <footer class="footer">
      <p>数码商城课程设计 © 2026</p>
    </footer>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'

const router = useRouter()
const store = useStore()

const token = computed(() => store.getters.token)
const userInfo = computed(() => store.getters.userInfo)

const handleLogout = () => {
  store.dispatch('logout')
  ElMessage.success('退出登录成功')
  router.push('/login')
}
</script>

<style scoped>
.front-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.top-header {
  background: #fff;
  border-bottom: 1px solid #eee;
}

.header-inner {
  width: 1200px;
  margin: 0 auto;
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.logo {
  font-size: 24px;
  font-weight: bold;
  color: #409eff;
  text-decoration: none;
}

.nav {
  display: flex;
  gap: 24px;
}

.nav a {
  color: #333;
  text-decoration: none;
}

.nav a.router-link-active {
  color: #409eff;
}

.user-area {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-area button {
  border: none;
  background: #409eff;
  color: #fff;
  padding: 6px 12px;
  border-radius: 4px;
  cursor: pointer;
}

.main-content {
  flex: 1;
  width: 1200px;
  margin: 20px auto;
}

.footer {
  text-align: center;
  padding: 24px;
  color: #999;
  border-top: 1px solid #eee;
}
</style>
