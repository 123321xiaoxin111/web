<template>
  <div class="order-detail">
    <h2>订单详情</h2>

    <el-card v-if="order.id">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="订单号">
          {{ order.orderNo }}
        </el-descriptions-item>

        <el-descriptions-item label="订单状态">
          {{ statusText(order.status) }}
        </el-descriptions-item>

        <el-descriptions-item label="收货人">
          {{ order.receiver }}
        </el-descriptions-item>

        <el-descriptions-item label="联系电话">
          {{ order.phone }}
        </el-descriptions-item>

        <el-descriptions-item label="收货地址" :span="2">
          {{ order.address }}
        </el-descriptions-item>

        <el-descriptions-item label="订单金额" :span="2">
          ¥{{ order.totalAmount }}
        </el-descriptions-item>
      </el-descriptions>

      <h3>商品明细</h3>

      <el-table :data="order.items" border>
        <el-table-column prop="goodsName" label="商品名称" />
        <el-table-column prop="price" label="单价" width="120" />
        <el-table-column prop="quantity" label="数量" width="120" />

        <el-table-column label="小计" width="120">
          <template #default="{ row }">
            ¥{{ (row.price * row.quantity).toFixed(2) }}
          </template>
        </el-table-column>
      </el-table>

      <div class="actions">
        <el-button @click="goOrders">返回订单列表</el-button>
      </div>
    </el-card>

    <el-empty v-else description="未找到订单" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
const order = ref({})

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

const loadOrder = () => {
  const orders = JSON.parse(localStorage.getItem('orders') || '[]')
  order.value =
    orders.find((item) => String(item.id) === String(route.params.id)) || {}
}

const goOrders = () => {
  router.push('/orders')
}

onMounted(() => {
  loadOrder()
})
</script>

<style scoped>
.actions {
  margin-top: 20px;
  text-align: right;
}
</style>
