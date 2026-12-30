import { createRouter, createWebHistory } from 'vue-router'
import store from './store'

const routes = [
  {
    path: '/',
    component: () => import('./layouts/FrontLayout.vue'),
    children: [
      {
        path: '',
        name: 'Home',
        component: () => import('./views/Home.vue'),
        meta: {
          title: '数码商城首页'
        }
      },
      {
        path: 'goods/:id',
        name: 'GoodsDetail',
        component: () => import('./views/GoodsDetail.vue'),
        meta: {
          title: '商品详情'
        }
      },
      {
        path: 'cart',
        name: 'Cart',
        component: () => import('./views/Cart.vue'),
        meta: {
          title: '购物车',
          requireAuth: true
        }
      },
      {
        path: 'order/confirm',
        name: 'OrderConfirm',
        component: () => import('./views/OrderConfirm.vue'),
        meta: {
          title: '确认订单',
          requireAuth: true
        }
      },
      {
        path: 'orders',
        name: 'OrderList',
        component: () => import('./views/OrderList.vue'),
        meta: {
          title: '我的订单',
          requireAuth: true
        }
      },
      {
        path: 'order/:id',
        name: 'OrderDetail',
        component: () => import('./views/OrderDetail.vue'),
        meta: {
          title: '订单详情',
          requireAuth: true
        }
      },
      {
        path: 'user',
        name: 'UserCenter',
        component: () => import('./views/UserCenter.vue'),
        meta: {
          title: '个人中心',
          requireAuth: true
        }
      }
    ]
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('./views/Login.vue'),
    meta: {
      title: '登录'
    }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('./views/Register.vue'),
    meta: {
      title: '注册'
    }
  },
  {
    path: '/admin',
    component: () => import('./layouts/AdminLayout.vue'),
    meta: {
      requireAuth: true,
      requireAdmin: true
    },
    children: [
      {
        path: '',
        name: 'AdminGoods',
        component: () => import('./views/admin/GoodsManage.vue'),
        meta: {
          title: '商品管理'
        }
      }
    ]
  },
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('./views/NotFound.vue'),
    meta: {
      title: '页面不存在'
    }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title ? `${to.meta.title} - 数码商城` : '数码商城'

  if (to.meta.requireAuth && !localStorage.getItem('token')) {
    next({
      path: '/login',
      query: {
        redirect: to.fullPath
      }
    })
    return
  }

  if (to.meta.requireAdmin && store.getters.role !== 'admin') {
    next('/')
    return
  }

  next()
})

export default router
