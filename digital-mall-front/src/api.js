import axios from 'axios'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

// 请求拦截器：自动携带 token
request.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token')

    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }

    return config
  },
  (error) => {
    return Promise.reject(error)
  }
)

// 响应拦截器：统一处理错误
request.interceptors.response.use(
  (response) => {
    const res = response.data

    if (res.code === 200) {
      return res
    }

    if (res.code === 401) {
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      window.location.href = '/login'
    }

    return Promise.reject(new Error(res.message || '请求失败'))
  },
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      window.location.href = '/login'
    }

    return Promise.reject(error)
  }
)

// 获取分类列表
export const getCategoryList = () => {
  return request.get('/category/list')
}

// 获取商品列表
export const getGoodsList = (params) => {
  return request.get('/goods/list', { params })
}

// 获取商品详情
export const getGoodsDetail = (id) => {
  return request.get(`/goods/${id}`)
}

// 注册：暂时使用模拟数据
export const register = (data) => {
  return new Promise((resolve) => {
    setTimeout(() => {
      resolve({
        code: 200,
        message: '注册成功',
        data: null
      })
    }, 300)
  })
}

// 登录：暂时使用模拟数据
export const login = (data) => {
  return new Promise((resolve) => {
    setTimeout(() => {
      resolve({
        code: 200,
        message: '登录成功',
        data: {
          token: 'mock-token-' + Date.now(),
          userInfo: {
            username: data.username,
            role: data.username === 'admin' ? 'admin' : 'user'
          }
        }
      })
    }, 300)
  })
}

// 退出登录
export const logout = () => {
  return request.post('/user/logout')
}

// 获取当前用户信息
export const getUserInfo = () => {
  return request.get('/user/info')
}

// 修改用户信息
export const updateUserInfo = (data) => {
  return request.put('/user/info', data)
}

// 地址列表
export const getAddressList = () => {
  return request.get('/address/list')
}

// 新增地址
export const addAddress = (data) => {
  return request.post('/address', data)
}

// 修改地址
export const updateAddress = (id, data) => {
  return request.put(`/address/${id}`, data)
}

// 删除地址
export const deleteAddress = (id) => {
  return request.delete(`/address/${id}`)
}

// 设置默认地址
export const setDefaultAddress = (id) => {
  return request.put(`/address/default/${id}`)
}

// 购物车列表
export const getCartList = () => {
  return request.get('/cart/list')
}

// 加入购物车
export const addCart = (data) => {
  return request.post('/cart', data)
}

// 修改购物车数量
export const updateCartQuantity = (id, quantity) => {
  return request.put(`/cart/${id}/quantity`, { quantity })
}

// 删除购物车商品
export const deleteCart = (id) => {
  return request.delete(`/cart/${id}`)
}

// 创建订单
export const createOrder = (data) => {
  return request.post('/order/create', data)
}

// 订单列表
export const getOrderList = (params) => {
  return request.get('/order/list', { params })
}

// 订单详情
export const getOrderDetail = (id) => {
  return request.get(`/order/${id}`)
}

// 后台商品分页列表
export const getAdminGoodsList = (params) => {
  return request.get('/admin/goods/list', { params })
}

// 后台新增商品
export const addAdminGoods = (data) => {
  return request.post('/admin/goods', data)
}

// 后台修改商品
export const updateAdminGoods = (id, data) => {
  return request.put(`/admin/goods/${id}`, data)
}

// 后台删除商品
export const deleteAdminGoods = (id) => {
  return request.delete(`/admin/goods/${id}`)
}

// 后台商品上下架
export const updateGoodsStatus = (id, status) => {
  return request.put(`/admin/goods/${id}/status`, { status })
}

export default request
