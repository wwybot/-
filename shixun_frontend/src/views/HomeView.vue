<template>
  <div class="home">
    <h1>欢迎进入实训管理系统</h1>
    <div class="card-box">
      <div class="card">商品总数：{{ goodsCount }}</div>
      <div class="card">用户总数：{{ userCount }}</div>
      <div class="card">订单总数：{{ orderCount }}</div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const goodsCount = ref(120)
const userCount = ref(38)
const orderCount = ref(210)
</script>

<style scoped>
.home { text-align: center; padding: 40px; }
.card-box { display: flex; justify-content: center; gap: 20px; margin-top: 30px; }
.card { width: 200px; height: 120px; background: #409eff; color: #fff;
  display: flex; align-items: center; justify-content: center;
  border-radius: 8px; font-size: 18px; }
</style>