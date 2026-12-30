<template>
  <div class="order-list">
    <h2>我的订单</h2>

    <el-empty v-if="orderList.length === 0" description="暂无订单" />

    <el-card v-for="order in orderList" :key="order.id" class="order-card">
      <div class="order-header">
        <span>订单号：{{ order.orderNo }}</span>
        <el-tag :type="statusType(order.status)">
          {{ statusText(order.status) }}
        </el-tag>
      </div>

      <div class="order-body">
        <div v-for="item in order.items" :key="item.id" class="order-item">
          <img :src="item.image" alt="商品图片" />
          <div>
            <p>{{ item.goodsName }}</p>
            <p>¥{{ item.price }} × {{ item.quantity }}</p>
          </div>
        </div>
      </div>

      <div class="order-footer">
        <span>合计：¥{{ order.totalAmount }}</span>
        <el-button @click="goDetail(order.id)">查看详情</el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const orderList = ref([])

const statusText = (status) => {
  const map = {
    0: '待付款',
    1: '待发货',
    2: '待收货',
    3: '已完成',
    4: '已取消'
  }
  return map[status] || '未知状态'
}

const statusType = (status) => {
  const map = {
    0: 'warning',
    1: 'primary',
    2: 'success',
    3: 'info',
    4: 'danger'
  }
  return map[status] || 'info'
}

const goDetail = (id) => {
  router.push(`/order/${id}`)
}

const loadOrders = () => {
  const localOrders = JSON.parse(localStorage.getItem('orders') || '[]')
  orderList.value = localOrders
}

onMounted(() => {
  loadOrders()
})
</script>

<style scoped>
.order-card {
  margin-bottom: 16px;
}

.order-header,
.order-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.order-body {
  padding: 16px 0;
}

.order-item {
  display: flex;
  gap: 12px;
  align-items: center;
  margin-bottom: 12px;
}

.order-item img {
  width: 64px;
  height: 64px;
  object-fit: cover;
  border-radius: 4px;
}
</style>
