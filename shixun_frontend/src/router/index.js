import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import HomeView from '../views/HomeView.vue'
import GoodsView from '../views/GoodsView.vue'
import UserView from '../views/UserView.vue'
import OrderView from '../views/OrderView.vue'

const routes = [
    { path: '/login', component: Login },
    { path: '/', component: HomeView },
    { path: '/goods', component: GoodsView },
    { path: '/user', component: UserView },
    { path: '/order', component: OrderView },
    { path: '/:pathMatch(.*)*', redirect: '/login' } // 404重定向到登录
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

// 简单的路由守卫（验证登录）
router.beforeEach((to, from, next) => {
    const isLogin = localStorage.getItem('token')
    if (to.path !== '/login' && !isLogin) {
        next('/login')
    } else {
        next()
    }
})

export default router