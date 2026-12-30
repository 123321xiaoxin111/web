<template>
  <div class="admin-layout">
    <aside class="sidebar">
      <h2>后台管理</h2>
      <router-link to="/admin">商品管理</router-link>
    </aside>

    <main class="admin-main">
      <router-view />
    </main>
  </div>
</template>

<script setup></script>

<style scoped>
.admin-layout {
  display: flex;
  min-height: 100vh;
}

.sidebar {
  width: 220px;
  background: #1f2937;
  color: #fff;
  padding: 24px 16px;
}

.sidebar h2 {
  font-size: 20px;
  margin-bottom: 24px;
}

.sidebar a {
  display: block;
  color: #d1d5db;
  text-decoration: none;
  padding: 10px 12px;
  border-radius: 4px;
  margin-bottom: 8px;
}

.sidebar a.router-link-active {
  background: #409eff;
  color: #fff;
}

.admin-main {
  flex: 1;
  padding: 24px;
  background: #f5f7fa;
}
</style>
