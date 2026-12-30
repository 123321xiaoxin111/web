<template>
  <div class="home">
    <header class="header">
      <h1>数码商城</h1>

      <div class="search-box">
        <input
          v-model="keyword"
          type="text"
          placeholder="搜索商品名称或描述"
          @keyup.enter="searchGoods"
        />
        <button @click="searchGoods">搜索</button>
      </div>
    </header>

    <nav class="category-list">
      <button
        :class="{ active: currentCategoryId === null }"
        @click="selectCategory(null)"
      >
        全部
      </button>

      <button
        v-for="item in categories"
        :key="item.id"
        :class="{ active: currentCategoryId === item.id }"
        @click="selectCategory(item.id)"
      >
        {{ item.name }}
      </button>
    </nav>

    <div class="goods-grid">
      <div
        v-for="goods in goodsList"
        :key="goods.id"
        class="goods-card"
        @click="goDetail(goods.id)"
      >
        <div class="goods-image">
          <img v-if="goods.image" :src="goods.image" alt="商品图片" />
          <span v-else>暂无图片</span>
        </div>

        <div class="goods-info">
          <h3>{{ goods.name }}</h3>
          <p>{{ goods.description }}</p>
          <div class="goods-bottom">
            <span class="price">¥{{ goods.price }}</span>
            <span class="sales">销量：{{ goods.sales }}</span>
          </div>
        </div>
      </div>
    </div>

    <div v-if="goodsList.length === 0" class="empty">暂无符合条件的商品</div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getCategoryList, getGoodsList } from '../api'

const router = useRouter()

const categories = ref([])
const goodsList = ref([])
const currentCategoryId = ref(null)
const keyword = ref('')

async function loadCategories() {
  const res = await getCategoryList()

  if (res.code === 200) {
    categories.value = res.data
  }
}

async function loadGoods() {
  const params = {}

  if (currentCategoryId.value !== null) {
    params.categoryId = currentCategoryId.value
  }

  if (keyword.value.trim() !== '') {
    params.keyword = keyword.value.trim()
  }

  const res = await getGoodsList(params)

  if (res.code === 200) {
    const data = res.data

    if (Array.isArray(data)) {
      goodsList.value = data
    } else if (data?.records) {
      goodsList.value = data.records
    } else if (data?.list) {
      goodsList.value = data.list
    } else {
      goodsList.value = []
    }
  }
}

function selectCategory(id) {
  currentCategoryId.value = id
  loadGoods()
}

function searchGoods() {
  loadGoods()
}

function goDetail(id) {
  router.push(`/goods/${id}`)
}

onMounted(() => {
  loadCategories()
  loadGoods()
})
</script>

<style scoped>
.home {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.header h1 {
  color: #2563eb;
}

.search-box {
  display: flex;
  gap: 10px;
}

.search-box input {
  width: 280px;
  height: 38px;
  padding: 0 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  outline: none;
}

.search-box button {
  height: 38px;
  padding: 0 18px;
  border: none;
  border-radius: 6px;
  background: #2563eb;
  color: white;
}

.category-list {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
  margin-bottom: 24px;
}

.category-list button {
  padding: 8px 16px;
  border: 1px solid #ddd;
  border-radius: 20px;
  background: white;
}

.category-list button.active {
  background: #2563eb;
  color: white;
  border-color: #2563eb;
}

.goods-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 18px;
}

.goods-card {
  background: white;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  cursor: pointer;
  transition: transform 0.2s;
}

.goods-card:hover {
  transform: translateY(-4px);
}

.goods-image {
  height: 160px;
  background: #e5e7eb;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #9ca3af;
}

.goods-info {
  padding: 14px;
}

.goods-info h3 {
  font-size: 16px;
  margin-bottom: 8px;
}

.goods-info p {
  font-size: 13px;
  color: #6b7280;
  height: 38px;
  overflow: hidden;
  margin-bottom: 12px;
}

.goods-bottom {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.price {
  color: #ef4444;
  font-weight: bold;
  font-size: 18px;
}

.sales {
  font-size: 12px;
  color: #9ca3af;
}

.empty {
  text-align: center;
  padding: 60px 0;
  color: #9ca3af;
}
</style>
