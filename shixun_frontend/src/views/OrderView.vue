<template>
  <div class="page">
    <h2>订单管理</h2>
    <table>
      <tr><th>订单号</th><th>商品</th><th>金额</th><th>状态</th></tr>
      <tr v-for="o in orders" :key="o.id">
        <td>{{ o.id }}</td>
        <td>{{ o.goodsName }}</td>
        <td>{{ o.price }}</td>
        <td>{{ o.status }}</td>
      </tr>
    </table>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const orders = ref([
  { id:1001, goodsName:'手机', price:3999, status:'已支付' },
  { id:1002, goodsName:'电脑', price:5999, status:'待支付' }
])
</script>

<style scoped>
.page{ padding:20px; }
table{ width:100%; border-collapse:collapse; margin-top:20px; }
td,th{ border:1px solid #ddd; padding:10px; }
</style>