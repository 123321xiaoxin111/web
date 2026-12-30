<template>
  <div class="order-confirm">
    <h2>确认订单</h2>

    <el-card>
      <h3>收货地址</h3>

      <el-radio-group v-model="addressId">
        <el-radio
          v-for="address in addressList"
          :key="address.id"
          :value="address.id"
        >
          {{ address.receiver }}，{{ address.phone }}，{{ address.detail }}
        </el-radio>
      </el-radio-group>

      <el-empty
        v-if="addressList.length === 0"
        description="暂无收货地址，请先到个人中心添加"
      />
    </el-card>

    <el-card style="margin-top: 16px">
      <h3>商品清单</h3>

      <el-table :data="selectedCartList" border>
        <el-table-column prop="name" label="商品名称" />
        <el-table-column prop="price" label="单价" width="120" />
        <el-table-column prop="quantity" label="数量" width="120" />
        <el-table-column label="小计" width="120">
          <template #default="{ row }">
            ¥{{ (row.price * row.quantity).toFixed(2) }}
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <div class="submit-bar">
      <div>
        应付金额：<span>¥{{ totalPrice.toFixed(2) }}</span>
      </div>
      <el-button type="primary" @click="submitOrder">提交订单</el-button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'

const router = useRouter()
const store = useStore()

const addressList = ref([])
const addressId = ref(null)

const selectedCartList = computed(() => store.getters.selectedCartList)
const totalPrice = computed(() => store.getters.totalPrice)

const loadAddresses = () => {
  addressList.value = JSON.parse(localStorage.getItem('addressList') || '[]')

  const defaultAddress = addressList.value.find((item) => item.isDefault === 1)

  if (defaultAddress) {
    addressId.value = defaultAddress.id
  } else if (addressList.value.length > 0) {
    addressId.value = addressList.value[0].id
  }
}

const submitOrder = () => {
  if (!addressId.value) {
    ElMessage.warning('请选择收货地址')
    return
  }

  if (selectedCartList.value.length === 0) {
    ElMessage.warning('请选择商品')
    return
  }

  const address = addressList.value.find((item) => item.id === addressId.value)

  const order = {
    id: Date.now(),
    orderNo: 'NO' + Date.now(),
    status: 1,
    totalAmount: totalPrice.value.toFixed(2),
    receiver: address.receiver,
    phone: address.phone,
    address: address.detail,
    items: selectedCartList.value.map((item) => ({
      id: item.id,
      goodsName: item.name,
      price: item.price,
      quantity: item.quantity,
      image: item.image
    }))
  }

  const orders = JSON.parse(localStorage.getItem('orders') || '[]')
  orders.unshift(order)
  localStorage.setItem('orders', JSON.stringify(orders))

  store.commit('CLEAR_SELECTED_CART')

  ElMessage.success('订单提交成功')
  router.push(`/order/${order.id}`)
}

onMounted(() => {
  loadAddresses()
})
</script>

<style scoped>
.submit-bar {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  gap: 24px;
  margin-top: 20px;
}

.submit-bar span {
  color: #f56c6c;
  font-size: 22px;
  font-weight: bold;
}
</style>
