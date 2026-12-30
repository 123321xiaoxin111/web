<template>
  <div class="user-center">
    <h2>个人中心</h2>

    <el-card>
      <h3>用户信息</h3>

      <el-form :model="userForm" label-width="100px" style="max-width: 500px">
        <el-form-item label="用户名">
          <el-input v-model="userForm.username" disabled />
        </el-form-item>

        <el-form-item label="昵称">
          <el-input v-model="userForm.nickname" />
        </el-form-item>

        <el-form-item label="手机号">
          <el-input v-model="userForm.phone" />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="saveUserInfo"> 保存修改 </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card style="margin-top: 16px">
      <div class="address-header">
        <h3>收货地址</h3>
        <el-button type="primary" @click="openAddressDialog()">
          新增地址
        </el-button>
      </div>

      <el-table :data="addressList" border>
        <el-table-column prop="receiver" label="收货人" />
        <el-table-column prop="phone" label="电话" />
        <el-table-column prop="detail" label="地址" />

        <el-table-column label="默认" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.isDefault === 1" type="success"> 默认 </el-tag>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="240">
          <template #default="{ row }">
            <el-button @click="openAddressDialog(row)">修改</el-button>
            <el-button @click="setDefault(row.id)">设为默认</el-button>
            <el-button type="danger" @click="removeAddress(row.id)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog
      v-model="dialogVisible"
      :title="addressForm.id ? '修改地址' : '新增地址'"
      width="500px"
    >
      <el-form :model="addressForm" label-width="80px">
        <el-form-item label="收货人">
          <el-input v-model="addressForm.receiver" />
        </el-form-item>

        <el-form-item label="手机号">
          <el-input v-model="addressForm.phone" />
        </el-form-item>

        <el-form-item label="详细地址">
          <el-input v-model="addressForm.detail" type="textarea" />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveAddress">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useStore } from 'vuex'
import { ElMessage, ElMessageBox } from 'element-plus'

const store = useStore()

const userForm = reactive({
  username: '',
  nickname: '',
  phone: ''
})

const addressList = ref([])
const dialogVisible = ref(false)

const addressForm = reactive({
  id: null,
  receiver: '',
  phone: '',
  detail: '',
  isDefault: 0
})

const loadUserInfo = () => {
  const userInfo = store.state.userInfo || {}

  userForm.username = userInfo.username || ''
  userForm.nickname = userInfo.nickname || userInfo.username || ''
  userForm.phone = userInfo.phone || ''
}

const saveUserInfo = () => {
  const userInfo = {
    ...(store.state.userInfo || {}),
    username: userForm.username,
    nickname: userForm.nickname,
    phone: userForm.phone
  }

  store.commit('SET_USER_INFO', userInfo)
  ElMessage.success('修改成功')
}

const loadAddresses = () => {
  addressList.value = JSON.parse(localStorage.getItem('addressList') || '[]')
}

const openAddressDialog = (row) => {
  if (row) {
    Object.assign(addressForm, row)
  } else {
    Object.assign(addressForm, {
      id: null,
      receiver: '',
      phone: '',
      detail: '',
      isDefault: addressList.value.length === 0 ? 1 : 0
    })
  }

  dialogVisible.value = true
}

const saveAddress = () => {
  if (!addressForm.receiver) {
    ElMessage.warning('请输入收货人')
    return
  }

  if (!addressForm.phone) {
    ElMessage.warning('请输入手机号')
    return
  }

  if (!addressForm.detail) {
    ElMessage.warning('请输入详细地址')
    return
  }

  if (addressForm.id) {
    const index = addressList.value.findIndex(
      (item) => item.id === addressForm.id
    )

    if (index !== -1) {
      addressList.value[index] = { ...addressForm }
    }
  } else {
    const newAddress = {
      ...addressForm,
      id: Date.now()
    }

    if (newAddress.isDefault === 1) {
      addressList.value.forEach((item) => {
        item.isDefault = 0
      })
    }

    addressList.value.push(newAddress)
  }

  localStorage.setItem('addressList', JSON.stringify(addressList.value))
  dialogVisible.value = false
  ElMessage.success('保存成功')
}

const removeAddress = async (id) => {
  await ElMessageBox.confirm('确定删除该地址吗？', '提示', {
    type: 'warning'
  })

  addressList.value = addressList.value.filter((item) => item.id !== id)
  localStorage.setItem('addressList', JSON.stringify(addressList.value))
  ElMessage.success('删除成功')
}

const setDefault = (id) => {
  addressList.value.forEach((item) => {
    item.isDefault = item.id === id ? 1 : 0
  })

  localStorage.setItem('addressList', JSON.stringify(addressList.value))
  ElMessage.success('设置成功')
}

onMounted(() => {
  loadUserInfo()
  loadAddresses()
})
</script>

<style scoped>
.address-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
