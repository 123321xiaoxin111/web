<template>
  <div class="detail">
    <button class="back" @click="goBack">返回首页</button>

    <div v-if="goods" class="detail-card">
      <div class="detail-image">
        <img v-if="goods.image" :src="goods.image" alt="商品图片" />
        <span v-else>暂无图片</span>
      </div>

      <div class="detail-info">
        <h2>{{ goods.name }}</h2>
        <p class="description">{{ goods.description }}</p>

        <div class="price-box">
          <span class="price">¥{{ goods.price }}</span>
        </div>

        <div class="meta">
          <span>库存：{{ goods.stock }}</span>
          <span>销量：{{ goods.sales }}</span>

          <el-button type="primary" @click="addToCart"> 加入购物车 </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'
import { getGoodsDetail } from '../api'

const route = useRoute()
const router = useRouter()
const store = useStore()

const goods = ref({})

const goBack = () => {
  router.push('/')
}

const loadGoodsDetail = async () => {
  try {
    const res = await getGoodsDetail(route.params.id)

    console.log('详情接口返回：', res)

    if (res.code === 200) {
      goods.value = res.data || {}
    } else {
      goods.value = {}
      ElMessage.error(res.message || '商品详情加载失败')
    }
  } catch (error) {
    console.error('商品详情加载失败：', error)
    goods.value = {}
  }
}

const addToCart = () => {
  if (!store.state.token) {
    ElMessage.warning('请先登录')
    router.push({
      path: '/login',
      query: {
        redirect: router.currentRoute.value.fullPath
      }
    })
    return
  }

  store.commit('ADD_CART', {
    id: goods.value.id,
    name: goods.value.name,
    price: goods.value.price,
    image: goods.value.image,
    quantity: 1
  })

  ElMessage.success('已加入购物车')
}

onMounted(() => {
  loadGoodsDetail()
})
</script>

<style scoped>
.detail-image {
  width: 420px;
  height: 420px;
  background: #f5f5f5;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  border-radius: 8px;
}

.detail-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.detail-image span {
  color: #999;
  font-size: 16px;
}

.detail {
  max-width: 1000px;
  margin: 0 auto;
  padding: 24px;
}

.back {
  margin-bottom: 20px;
  padding: 8px 14px;
  border: 1px solid #ddd;
  border-radius: 6px;
  background: white;
}

.detail-card {
  display: flex;
  gap: 30px;
  background: white;
  padding: 30px;
  border-radius: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.detail-image {
  width: 360px;
  height: 360px;
  background: #e5e7eb;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #9ca3af;
}

.detail-info {
  flex: 1;
}

.detail-info h2 {
  margin-bottom: 16px;
}

.description {
  color: #6b7280;
  line-height: 1.8;
  margin-bottom: 24px;
}

.price-box {
  margin-bottom: 24px;
}

.price {
  color: #ef4444;
  font-size: 32px;
  font-weight: bold;
}

.meta {
  display: flex;
  gap: 24px;
  color: #6b7280;
}
</style>
