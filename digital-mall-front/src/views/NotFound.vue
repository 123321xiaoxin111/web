<template>
  <div class="not-found">
    <h1>404</h1>
    <p>页面不存在</p>
    <router-link to="/">返回首页</router-link>
  </div>
</template>

<script setup></script>

<style scoped>
.not-found {
  text-align: center;
  padding: 120px 0;
}

.not-found h1 {
  font-size: 72px;
  color: #409eff;
}

.not-found a {
  color: #409eff;
  text-decoration: none;
}
</style>
