# 外卖点餐系统

[99源码网 · 项目介绍与原系统资料](https://ym.maptoface.com/archives/57102)

系统将点餐和配送分成两个环节。顾客浏览菜品并下单，商家处理订单，骑手跟进配送。管理端另有分类、公告和商品评价模块。

## 原系统运行截图

图片来自原项目的运行记录。公开仓库只提供空表结构，初始化后不会自动出现图中的业务数据。

**图 1　点餐首页与导航**

![点餐首页与导航](docs/1.jpg)

**图 2　菜品详情**

![菜品详情](docs/2.jpg)

**图 3　管理端工作台**

![管理端工作台](docs/3.jpg)

**图 4　后台菜品列表**

![后台菜品列表](docs/4.jpg)

## 架构与源码导航

| 位置 | 建议阅读顺序 |
| --- | --- |
| [应用入口](src/main/java/com/SpringbootSchemaApplication.java) | 启动 Spring Boot，加载数据源和资源映射 |
| [核心控制器](src/main/java/com/controller/DingdanController.java) | 查阅请求参数，再跟进对应的服务与 Mapper |
| [前台](src/main/resources/front/front/index.html) | 从导航进入业务页面 |
| [管理端](src/main/resources/admin/admin/package.json) | Vue CLI 的开发、打包命令及前端依赖 |

### 关键数据关系

`caipinfenlei` 与 `caipin` 描述菜单。核对履约情况时，从顾客订单 `dingdan` 追踪到配送单 `peisongdan` 和骑手 `qishou`，评价记录位于 `shangpinpingjia`。

## 在本地运行

建议用 JDK 8、Maven 3、MySQL 5.7 在本地复现。管理端单独使用 Node.js 14 与 npm 6，旧依赖请在隔离环境安装。

### 1. 准备数据库

在 MySQL 客户端中使用独立的测试库，先将 SOURCE 后的路径替换为 [schema.sql](schema.sql) 的绝对路径。脚本共定义 13 张表。

~~~sql
CREATE DATABASE foodtakeout CHARACTER SET utf8mb4;
USE foodtakeout;
SOURCE D:/demo/meal-delivery-boot/schema.sql;
SHOW TABLES;
~~~

### 2. 配置与启动

[application.yml](src/main/resources/application.yml) 使用 `DB_USERNAME` 和 `DB_PASSWORD`。请在本地 IDE 的运行配置中设置这两个环境变量并启动 `com.SpringbootSchemaApplication`，或在已设置变量的终端运行下列命令。

~~~sh
mvn spring-boot:run
~~~

另开终端启动管理端，访问控制台输出的地址。

~~~sh
cd src/main/resources/admin/admin
npm install
npm run serve
~~~

### 3. 验证入口与排错

前台地址为 `http://localhost:8080/springbootXX15T/front/index.html`。若样式可见但接口返回 404，检查 `server.servlet.context-path` 与管理端 `src/utils/base.js` 的大小写。若数据库连接失败，先确认本地服务的端口和库名。

初始数据为空，轮播内容与上传素材需自行补充。前台可注册测试用户，后台需按 `UserController` 登录逻辑初始化本地 `users` 记录。地图功能需要开发者自行配置高德地图 Key。管理端读取 VUE_APP_AMAP_KEY，前台如需地图请在对应页面的地图脚本地址中配置 key 参数。

### 4. 业务验证建议

用虚构商家录入一个分类和两道菜，检查页面筛选结果。提交测试订单后，比对下单数量、总价以及配送单中的关联信息。无需真实支付或使用真实地址。

## 适用范围

已核对源码入口、数据库表名和配图路径。以上为本地复现步骤，未完成整套系统的编译、数据库导入与联机测试。旧依赖及原有权限逻辑需要进一步审查，仅建议在隔离环境学习。请使用虚构数据，不要开放公网访问。

## 许可

自有代码使用 [MIT](LICENSE)。保留原作者注释，第三方库、界面组件与素材按各自许可使用。
