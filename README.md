\# 数码商城项目

> 技术栈：SpringBoot + MyBatis + Vue3 + Vite + Element Plus + MySQL



\## 一、环境要求

\- JDK：17

\- MySQL：8.0

\- Node.js：18+

\- 开发工具：IDEA、VSCode、Navicat



\## 二、启动顺序与端口

1\. 启动 MySQL，导入 `db/init.sql`

2\. 启动后端 SpringBoot 项目，端口：8080

3\. 启动前端 Vue 项目，端口：5173



访问地址：

前端：http://localhost:5173

后端接口：http://localhost:8080



\## 三、默认账号

\- 普通用户：账号 user  密码 123456

\- 管理员：账号 admin  密码 123456



\## 四、接口清单

\- `POST /api/user/login` 用户登录

\- `GET /api/goods/list` 商品列表

\- `GET /api/goods/{id}` 商品详情

\- `GET /api/category/list` 分类列表

\- `POST /api/cart/add` 加入购物车

\- `POST /api/order/create` 创建订单



\## 五、日志说明

\- 后端日志在 IDEA 控制台输出；

\- 也可以在项目 logs 目录查看运行日志。



\## 六、常见问题

1\. 401：JWT 未放行，检查拦截器排除路径

2\. 404：核对接口路径、Vite 代理配置

3\. 跨域：确认后端跨域配置 / 前端代理生效

4\. 数据库连接失败：核对 application.yml 数据库账号密码

