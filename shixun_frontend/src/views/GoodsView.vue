<template>
  <div class="page">
    <h2>商品管理</h2>
    <button @click="add">新增商品</button>
    <table>
      <tr><th>ID</th><th>名称</th><th>价格</th><th>操作</th></tr>
      <tr v-for="item in list" :key="item.id">
        <td>{{ item.id }}</td>
        <td>{{ item.name }}</td>
        <td>{{ item.price }}</td>
        <td>
          <button @click="edit(item)">编辑</button>
          <button @click="del(item.id)">删除</button>
        </td>
      </tr>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'
const list = ref([])
const api = axios.create({ baseURL: 'http://localhost:8080' })

onMounted(() => api.get('/goods/list').then(res => list.value = res.data))
const add = () => alert('打开新增')
const edit = (item) => alert('编辑：' + item.name)
const del = (id) => confirm('确定删除？') && api.delete('/goods/delete/' + id).then(() => location.reload())
</script>

<style scoped>
.page{ padding:20px; }
table{ width:100%; margin-top:20px; border-collapse:collapse; }
td,th{ border:1px solid #ddd; padding:10px; text-align:center; }
button{ margin:0 5px; padding:5px 10px; }
</style>