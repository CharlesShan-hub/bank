<template>
  <router-view />
</template>

<style>
* {
  margin: 0;
  padding: 0;
}
html,
body,
#app {
  height: 100%;
}
body {
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', sans-serif;
  background: #f2f5f9;
}
/* 全局微调：卡片圆角加淡阴影，页面整体更柔和 */
.el-card {
  border-radius: 10px;
  border: none;
  box-shadow: 0 2px 8px rgba(0, 21, 41, 0.08) !important;
}
</style>
