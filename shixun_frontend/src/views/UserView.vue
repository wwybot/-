<template>
  <div class="page">
    <h2>用户管理</h2>
    <table>
      <tr><th>ID</th><th>用户名</th><th>状态</th></tr>
      <tr v-for="u in users" :key="u.id">
        <td>{{ u.id }}</td>
        <td>{{ u.username }}</td>
        <td>正常</td>
      </tr>
    </table>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const users = ref([
  { id:1, username:'zhangsan' },
  { id:2, username:'lisi' }
])
</script>

<style scoped>
.page{ padding:20px; }
table{ width:100%; border-collapse:collapse; margin-top:20px; }
td,th{ border:1px solid #ddd; padding:10px; }
</style>