import { createStore } from 'vuex'

export default createStore({
  state: {
    token: localStorage.getItem('token') || '',
    userInfo: JSON.parse(localStorage.getItem('userInfo') || 'null'),
    cartList: JSON.parse(localStorage.getItem('cartList') || '[]')
  },
  getters: {
    token: (state) => state.token,
    userInfo: (state) => state.userInfo,
    role: (state) => state.userInfo?.role || 'user',
    cartCount: (state) => {
      return state.cartList.reduce((sum, item) => sum + item.quantity, 0)
    },
    selectedCartList: (state) => {
      return state.cartList.filter((item) => item.checked)
    },
    totalPrice: (state, getters) => {
      return getters.selectedCartList.reduce((sum, item) => {
        return sum + Number(item.price) * item.quantity
      }, 0)
    }
  },
  mutations: {
    SET_TOKEN(state, token) {
      state.token = token
      localStorage.setItem('token', token)
    },
    SET_USER_INFO(state, userInfo) {
      state.userInfo = userInfo
      localStorage.setItem('userInfo', JSON.stringify(userInfo))
    },
    CLEAR_USER(state) {
      state.token = ''
      state.userInfo = null
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
    },
    SET_CART_LIST(state, list) {
      state.cartList = list
      localStorage.setItem('cartList', JSON.stringify(list))
    },
    ADD_CART(state, goods) {
      const exist = state.cartList.find((item) => item.id === goods.id)

      if (exist) {
        exist.quantity += goods.quantity
      } else {
        state.cartList.push({
          ...goods,
          quantity: goods.quantity || 1,
          checked: true
        })
      }

      localStorage.setItem('cartList', JSON.stringify(state.cartList))
    },
    UPDATE_CART_QUANTITY(state, { id, quantity }) {
      const item = state.cartList.find((item) => item.id === id)
      if (item) {
        item.quantity = quantity
      }
      localStorage.setItem('cartList', JSON.stringify(state.cartList))
    },
    TOGGLE_CART_CHECK(state, id) {
      const item = state.cartList.find((item) => item.id === id)
      if (item) {
        item.checked = !item.checked
      }
      localStorage.setItem('cartList', JSON.stringify(state.cartList))
    },
    TOGGLE_ALL_CHECK(state, checked) {
      state.cartList.forEach((item) => {
        item.checked = checked
      })
      localStorage.setItem('cartList', JSON.stringify(state.cartList))
    },
    REMOVE_CART(state, id) {
      state.cartList = state.cartList.filter((item) => item.id !== id)
      localStorage.setItem('cartList', JSON.stringify(state.cartList))
    },
    CLEAR_SELECTED_CART(state) {
      state.cartList = state.cartList.filter((item) => !item.checked)
      localStorage.setItem('cartList', JSON.stringify(state.cartList))
    }
  },
  actions: {
    logout({ commit }) {
      commit('CLEAR_USER')
    }
  }
})
