<template>
  <div class="login-page">
    <div class="login-card">
      <h2>系统登录</h2>

      <!-- 错误提示 -->
      <div class="error" v-if="errorMsg">{{ errorMsg }}</div>

      <!-- 登录表单 -->
      <div class="form-item">
        <label>账号</label>
        <input
            v-model="account"
            type="text"
            placeholder="演示账号：123456"
        >
      </div>

      <div class="form-item">
        <label>密码</label>
        <input
            v-model="password"
            type="password"
            placeholder="请输入密码"
        >
      </div>

      <button
          @click="login"
          class="login-btn"
          :disabled="loading"
      >
        {{ loading ? '登录中...' : '登录' }}
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

const router = useRouter()
const account = ref('')
const password = ref('')
const errorMsg = ref('')
const loading = ref(false)

// 与后端约定：POST /user/login，Body { account, password }；统一 Result { code, message, data }
const login = async () => {
  if (!account.value || !password.value) {
    errorMsg.value = '账号和密码不能为空'
    return
  }

  loading.value = true
  errorMsg.value = ''

  try {
    const res = await axios.post('/api/user/login', {
      account: account.value,
      password: password.value
    })
    const body = res.data
    if (body.code !== 200) {
      errorMsg.value = body.message || '账号或密码错误'
      return
    }
    const token = body.data?.token
    if (!token) {
      errorMsg.value = '登录响应异常，未返回 token'
      return
    }
    localStorage.setItem('token', token)
    router.push('/')
  } catch (err) {
    errorMsg.value =
      err.response?.data?.message || '登录失败，请检查账号或密码'
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
}

.login-card {
  width: 400px;
  background: white;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

h2 {
  text-align: center;
  margin-bottom: 20px;
  color: #333;
}

.form-item {
  margin-bottom: 20px;
}

.form-item label {
  display: block;
  margin-bottom: 8px;
  color: #666;
}

.form-item input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
}

.login-btn {
  width: 100%;
  padding: 12px;
  background: #409eff;
  color: white;
  border: none;
  border-radius: 4px;
  font-size: 16px;
  cursor: pointer;
}

.login-btn:disabled {
  background: #a0cfff;
  cursor: not-allowed;
}

.error {
  color: #f56c6c;
  text-align: center;
  margin-bottom: 15px;
}
</style>