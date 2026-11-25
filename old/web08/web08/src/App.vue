<template>
  <!-- 根组件：整个应用就是一个路由出口 -->
  <router-view />
</template>

<!-- 全局样式：把 Element Plus 主色改成绿色，和默认蓝色主题区分开 -->
<style>
:root {
  --el-color-primary: #2e7d32;
  --el-color-primary-light-3: #4caf50;
  --el-color-primary-light-5: #81c784;
  --el-color-primary-light-7: #a5d6a7;
  --el-color-primary-light-8: #c8e6c9;
  --el-color-primary-light-9: #e8f5e9;
  --el-color-primary-dark-2: #1b5e20;
}
</style>
