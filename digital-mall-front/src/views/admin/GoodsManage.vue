<template>
  <div class="goods-manage">
    <h2>商品管理</h2>

    <div class="toolbar">
      <el-input
        v-model="keyword"
        placeholder="搜索商品名称"
        style="width: 240px"
        @keyup.enter="loadGoods"
      />
      <el-button type="primary" @click="loadGoods">查询</el-button>
      <el-button type="success" @click="openDialog()">新增商品</el-button>
    </div>

    <el-table :data="goodsList" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="商品名称" />
      <el-table-column prop="price" label="价格" width="120" />
      <el-table-column prop="stock" label="库存" width="120" />
      <el-table-column prop="sales" label="销量" width="120" />

      <el-table-column label="状态" width="120">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ row.status === 1 ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column label="操作" width="280">
        <template #default="{ row }">
          <el-button @click="openDialog(row)">修改</el-button>
          <el-button @click="toggleStatus(row)">
            {{ row.status === 1 ? '下架' : '上架' }}
          </el-button>
          <el-button type="danger" @click="removeGoods(row.id)">
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      style="margin-top: 16px; justify-content: flex-end"
      layout="total, prev, pager, next"
      :total="total"
      :page-size="pageSize"
      :current-page="pageNum"
      @current-change="handlePageChange"
    />

    <el-dialog
      v-model="dialogVisible"
      :title="form.id ? '修改商品' : '新增商品'"
      width="560px"
    >
      <el-form :model="form" label-width="90px">
        <el-form-item label="商品名称">
          <el-input v-model="form.name" />
        </el-form-item>

        <el-form-item label="商品描述">
          <el-input v-model="form.description" type="textarea" />
        </el-form-item>

        <el-form-item label="价格">
          <el-input-number v-model="form.price" :min="0" />
        </el-form-item>

        <el-form-item label="库存">
          <el-input-number v-model="form.stock" :min="0" />
        </el-form-item>

        <el-form-item label="图片地址">
          <el-input v-model="form.image" placeholder="/images/xxx.jpg" />
        </el-form-item>

        <el-form-item label="分类ID">
          <el-input-number v-model="form.categoryId" :min="1" />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveGoods">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  getAdminGoodsList,
  addAdminGoods,
  updateAdminGoods,
  deleteAdminGoods,
  updateGoodsStatus
} from '../../api'

const goodsList = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const keyword = ref('')
const dialogVisible = ref(false)

const form = reactive({
  id: null,
  name: '',
  description: '',
  price: 0,
  stock: 0,
  image: '',
  categoryId: 1
})

const loadGoods = async () => {
  const res = await getAdminGoodsList({
    pageNum: pageNum.value,
    pageSize: pageSize.value,
    keyword: keyword.value
  })

  goodsList.value = res.data?.records || res.data?.list || res.data || []
  total.value = res.data?.total || goodsList.value.length
}

const handlePageChange = (page) => {
  pageNum.value = page
  loadGoods()
}

const openDialog = (row) => {
  if (row) {
    Object.assign(form, row)
  } else {
    Object.assign(form, {
      id: null,
      name: '',
      description: '',
      price: 0,
      stock: 0,
      image: '',
      categoryId: 1
    })
  }

  dialogVisible.value = true
}

const saveGoods = async () => {
  if (form.id) {
    await updateAdminGoods(form.id, form)
  } else {
    await addAdminGoods(form)
  }

  ElMessage.success('保存成功')
  dialogVisible.value = false
  loadGoods()
}

const toggleStatus = async (row) => {
  const status = row.status === 1 ? 0 : 1
  await updateGoodsStatus(row.id, status)
  ElMessage.success('状态修改成功')
  loadGoods()
}

const removeGoods = async (id) => {
  await ElMessageBox.confirm('确定删除该商品吗？', '提示', {
    type: 'warning'
  })

  await deleteAdminGoods(id)
  ElMessage.success('删除成功')
  loadGo
}

onMounted(() => {
  loadGoods()
})
</script>
