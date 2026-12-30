<template>
  <div class="cart-page">
    <h2>购物车</h2>

    <el-empty v-if="cartList.length === 0" description="购物车还是空的" />

    <template v-else>
      <el-table :data="cartList" border>
        <el-table-column width="60">
          <template #default="{ row }">
            <el-checkbox
              :model-value="row.checked"
              @change="toggleCheck(row.id)"
            />
          </template>
        </el-table-column>

        <el-table-column label="商品" min-width="200">
          <template #default="{ row }">
            <div class="goods-cell">
              <img :src="row.image" alt="商品图片" />
              <span>{{ row.name }}</span>
            </div>
          </template>
        </el-table-column>

        <el-table-column prop="price" label="单价" width="120" />

        <el-table-column label="数量" width="160">
          <template #default="{ row }">
            <el-input-number
              :model-value="row.quantity"
              :min="1"
              @change="(value) => updateQuantity(row.id, value)"
            />
          </template>
        </el-table-column>

        <el-table-column label="小计" width="120">
          <template #default="{ row }">
            ¥{{ (row.price * row.quantity).toFixed(2) }}
          </template>
        </el-table-column>

        <el-table-column label="操作" width="100">
          <template #default="{ row }">
            <el-button type="danger" @click="removeItem(row.id)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="cart-footer">
        <el-checkbox :model-value="allChecked" @change="toggleAll">
          全选
        </el-checkbox>

        <div class="total">
          合计：<span>¥{{ totalPrice.toFixed(2) }}</span>
        </div>

        <el-button type="primary" @click="goConfirm"> 去结算 </el-button>
      </div>
    </template>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage, ElMessageBox } from 'element-plus'

const router = useRouter()
const store = useStore()

const cartList = computed(() => store.state.cartList)
const totalPrice = computed(() => store.getters.totalPrice)
const allChecked = computed(() => {
  return (
    cartList.value.length > 0 && cartList.value.every((item) => item.checked)
  )
})

const toggleCheck = (id) => {
  store.commit('TOGGLE_CART_CHECK', id)
}

const toggleAll = (checked) => {
  store.commit('TOGGLE_ALL_CHECK', checked)
}

const updateQuantity = (id, quantity) => {
  store.commit('UPDATE_CART_QUANTITY', { id, quantity })
}

const removeItem = async (id) => {
  await ElMessageBox.confirm('确定删除该商品吗？', '提示', {
    type: 'warning'
  })

  store.commit('REMOVE_CART', id)
  ElMessage.success('删除成功')
}

const goConfirm = () => {
  if (store.getters.selectedCartList.length === 0) {
    ElMessage.warning('请先选择商品')
    return
  }

  router.push('/order/confirm')
}
</script>

<style scoped>
.goods-cell {
  display: flex;
  align-items: center;
  gap: 12px;
}

.goods-cell img {
  width: 56px;
  height: 56px;
  object-fit: cover;
  border-radius: 4px;
}

.cart-footer {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  gap: 24px;
  margin-top: 20px;
}

.total span {
  color: #f56c6c;
  font-size: 22px;
  font-weight: bold;
}
</style>
