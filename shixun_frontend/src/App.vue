<template>
  <div id="app">
    <!-- 只在非登录页面显示菜单 -->
    <div class="menu" v-if="$route.path !== '/login'">
      <router-link to="/">首页</router-link>
      <router-link to="/goods">商品管理</router-link>
      <router-link to="/user">用户管理</router-link>
      <router-link to="/order">订单管理</router-link>
      <button @click="logout">退出登录</button>
    </div>

    <router-view/>
  </div>
</template>

<script setup>
import axios from 'axios'
import { useRouter } from 'vue-router'

const router = useRouter()

const logout = async () => {
  const token = localStorage.getItem('token')
  if (token) {
    try {
      await axios.post(
        '/api/user/logout',
        {},
        { headers: { Authorization: `Bearer ${token}` } }
      )
    } catch {
      // 仍清理本地登录态
    }
  }
  localStorage.removeItem('token')
  router.push('/login')
}
</script>

<style>
.menu {
  background: #333;
  padding: 15px;
}

.menu a, .menu button {
  color: #fff;
  margin: 0 15px;
  text-decoration: none;
  background: transparent;
  border: none;
  cursor: pointer;
  font-size: 16px;
}

.menu a:hover, .menu button:hover {
  color: #409eff;
}
</style>