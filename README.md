# 校园二手交易平台

## 一、项目简介

校园二手交易平台是一个基于 Spring Boot、MyBatis 和 MySQL
开发的校园二手商品交易后端系统。

系统面向校园用户，提供用户注册、登录、商品发布、商品搜索、
商品收藏、订单创建及订单确认等功能，满足校园闲置物品交易的
基本需求。

项目采用 RESTful API 风格，通过 JWT 实现用户身份认证，
使用 BCrypt 进行密码加密，并结合 Spring 事务管理、商品状态
控制和数据库索引设计，提高系统的安全性与数据一致性。

## 二、技术栈

| 技术 | 用途 |
| --- | --- |
| Java | 后端开发语言 |
| Spring Boot | 后端应用开发框架 |
| MyBatis | 数据持久层框架 |
| MySQL | 关系型数据库 |
| JWT | 用户身份认证 |
| BCrypt | 用户密码加密 |
| Maven | 项目构建与依赖管理 |
| Apifox | 接口调试与功能测试 |
| Python | 并发购买测试 |
| IntelliJ IDEA | Java 开发工具 |

## 三、系统功能

### 1. 用户模块

- 用户注册
- 用户登录
- 获取当前用户信息
- JWT 身份认证
- BCrypt 密码加密
- 用户状态校验
- 用户名重复校验

### 2. 商品分类模块

- 查询商品分类
- 商品分类合法性校验

### 3. 商品管理模块

- 发布商品
- 查询商品列表
- 查询商品详情
- 商品关键词搜索
- 商品分类筛选
- 商品分页查询
- 修改商品信息
- 商品上架与下架
- 删除商品
- 商品所有权校验
- 已关联订单的商品保护

### 4. 商品收藏模块

- 添加商品收藏
- 取消商品收藏
- 查询收藏列表
- 检查商品收藏状态
- 防止重复收藏

### 5. 订单管理模块

- 创建商品订单
- 查询买家订单
- 查询卖家订单
- 卖家确认订单
- 禁止购买自己发布的商品
- 防止重复购买
- 订单操作权限校验
- 防止重复确认订单

## 四、系统架构

系统采用分层架构，将接口处理、业务逻辑和数据库操作分离。

```text
客户端 / Apifox
       |
       v
Controller 控制层
       |
       v
Service 业务逻辑层
       |
       v
Mapper 数据持久层
       |
       v
MySQL 数据库
```

各层职责：

- Controller：接收请求、调用业务层并返回结果。
- Service：处理业务逻辑、参数校验、权限校验和事务管理。
- Mapper：负责数据库查询、插入、修改和删除。
- Entity：定义数据库实体对象。
- DTO：封装客户端请求参数。
- VO：封装接口返回对象。
- Interceptor：负责 JWT 身份认证。
- Common：提供统一响应结果和分页结果封装。

## 五、项目目录结构

## 五、项目目录结构

```text
campus-market/
├── .mvn/                          Maven Wrapper 配置
├── sql/
│   └── campus_market.sql          数据库初始化脚本
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── common/            统一响应与分页封装
│   │   │   ├── config/            系统配置
│   │   │   ├── controller/        接口控制层
│   │   │   ├── dto/               请求数据传输对象
│   │   │   ├── entity/            数据库实体类
│   │   │   ├── interceptor/       JWT 身份认证拦截器
│   │   │   ├── mapper/            数据持久层
│   │   │   ├── service/           业务逻辑层
│   │   │   ├── util/              工具类
│   │   │   ├── vo/                响应数据对象
│   │   │   └── DemoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/                      测试代码目录
├── .gitattributes                 Git 文件属性配置
├── .gitignore                     Git 文件忽略规则
├── mvnw                           Linux/macOS Maven 启动脚本
├── mvnw.cmd                       Windows Maven 启动脚本
├── pom.xml                        Maven 依赖与构建配置
└── README.md                      项目说明文档
```

## 六、数据库设计

数据库名称：campus_market

| 数据表 | 说明 |
| --- | --- |
| t_user | 用户信息表 |
| t_category | 商品分类表 |
| t_product | 商品信息表 |
| t_favorite | 商品收藏表 |
| t_order | 商品订单表 |

### 数据表关系

- 一个用户可以发布多个商品。
- 一个商品分类可以包含多个商品。
- 一个用户可以收藏多个商品。
- 一个商品可以被多个用户收藏。
- 一个用户可以作为买家或卖家参与多个订单。
- 当前业务规则下，一个商品只允许成功创建一次购买订单。

## 七、API 接口设计

### 用户模块

| 请求方式 | 接口 | 功能 |
| --- | --- | --- |
| POST | /api/user/register | 用户注册 |
| POST | /api/user/login | 用户登录 |
| GET | /api/user/info | 获取当前用户信息 |

### 商品模块

| 请求方式 | 接口 | 功能 |
| --- | --- | --- |
| GET | /api/category/list | 查询商品分类 |
| POST | /api/product/publish | 发布商品 |
| GET | /api/product/list | 查询商品列表 |
| GET | /api/product/detail/{id} | 查询商品详情 |
| GET | /api/product/search | 搜索与分页查询 |
| PUT | /api/product/update/{id} | 修改商品信息 |
| PUT | /api/product/status/{id} | 商品上下架 |
| DELETE | /api/product/delete/{id} | 删除商品 |

### 收藏模块

| 请求方式 | 功能 |
| --- | --- |
| POST | 添加收藏 |
| DELETE | 取消收藏 |
| GET | 查询收藏列表 |
| GET | 检查收藏状态 |

### 订单模块

| 请求方式 | 接口 | 功能 |
| --- | --- | --- |
| POST | /api/order/create | 创建订单 |
| GET | /api/order/buyer | 查询买家订单 |
| GET | /api/order/seller | 查询卖家订单 |
| PUT | 确认订单接口 | 卖家确认订单 |

## 八、核心技术与项目亮点

### 1. JWT 身份认证

用户登录成功后，系统生成 JWT Token。

客户端访问需要登录的接口时，通过请求头携带 Token：

```text
Authorization: Bearer <token>
```

后端通过 JWT 拦截器校验 Token 的合法性及有效期，
解析当前用户 ID，并将用户身份传递给业务层。

### 2. BCrypt 密码加密

用户注册时使用 BCrypt 对密码进行哈希处理，
数据库不保存用户明文密码。

用户登录时，通过 PasswordEncoder.matches()
验证输入密码与数据库中的密码哈希是否匹配。

### 3. 商品操作权限控制

修改商品、删除商品以及修改商品状态时，
系统校验当前登录用户是否为商品发布者。

通过业务层权限校验及 SQL 更新条件限制，
防止用户非法操作其他用户发布的商品。

### 4. MyBatis 动态 SQL 与分页查询

使用 MyBatis 动态 SQL 实现商品关键词搜索和分类筛选。

通过 COUNT 查询统计符合条件的商品总数，
结合 LIMIT 实现数据库分页，避免一次性返回大量商品数据。

### 5. Spring 事务管理

订单创建操作使用 @Transactional 进行事务管理。

将订单写入和商品状态更新纳入同一事务，
当商品状态更新失败时回滚订单操作，
保证订单数据与商品状态的一致性。

### 6. 并发购买控制

通过带有商品状态条件的 SQL 更新语句，
限制只有处于上架状态的商品才能完成购买。

```sql
UPDATE t_product
SET status = 1
WHERE id = ?
  AND status = 0;
```

根据 SQL 更新影响行数判断商品状态是否更新成功，
并结合事务回滚机制，防止重复创建购买订单。

### 7. 已关联订单的商品保护

商品关联订单后，系统限制商品修改、删除及上下架操作，
避免交易记录与商品信息出现不一致。

### 8. 数据库索引设计

针对商品分页查询和分类筛选场景建立联合索引：

```sql
CREATE INDEX idx_status_time
ON t_product(status, create_time, id);

CREATE INDEX idx_category_status_time
ON t_product(category_id, status, create_time, id);
```

使用 EXPLAIN 分析 SQL 执行计划。

在当前测试数据下，商品分页查询实际使用
idx_status_time 索引，未出现全表扫描和额外文件排序。

分类联合索引已建立，但当前测试中优化器仍选择
idx_status_time，尚未进行大规模数据性能验证。

## 九、系统测试

### 1. 功能测试

使用 Apifox 对系统接口进行测试，主要包括：

- 用户注册与登录测试
- Token 身份认证测试
- 商品发布与查询测试
- 商品搜索与分页测试
- 商品修改与删除测试
- 商品收藏测试
- 订单创建与确认测试
- 非法操作与权限校验测试
- 已关联订单的商品保护测试

### 2. 并发购买测试

使用 Python threading 和 requests 模拟两个不同用户
同时购买同一件商品。

测试商品：宿舍 LED 台灯

商品 ID：4

| 测试项目 | 测试结果 |
| --- | --- |
| 并发请求数量 | 2 |
| 成功购买数量 | 1 |
| 业务拒绝数量 | 1 |
| 其他异常数量 | 0 |
| 数据库实际订单数量 | 1 |
| 商品最终状态 | 1（不可购买） |

测试结果表明，在本次双用户并发购买场景下，
系统仅成功创建一条订单，未出现重复购买，
且订单数据与商品状态保持一致。

## 十、项目启动说明

### 1. 环境准备

- JDK
- Maven
- MySQL
- IntelliJ IDEA
- Apifox

具体版本以项目实际配置为准。

### 2. 创建数据库

```sql
CREATE DATABASE IF NOT EXISTS campus_market
DEFAULT CHARACTER SET utf8mb4;
```

导入项目对应的数据库初始化脚本。

### 3. 修改项目配置

在 Spring Boot 配置文件中设置：

- MySQL 数据库连接地址
- 数据库用户名
- 数据库密码
- JWT 密钥
- JWT 有效期

请勿将真实数据库密码及 JWT 密钥上传至公开代码仓库。

### 4. 启动项目

运行 DemoApplication.java，启动 Spring Boot 服务。

默认接口访问地址：

```text
http://localhost:8080
```

### 5. 接口测试

使用 Apifox 导入或配置接口。

首先完成用户注册与登录，获取 JWT Token，
再调用需要身份认证的业务接口。

## 十一、项目总结

本项目完成了校园二手交易平台的核心后端业务开发，
实现了从用户认证、商品发布、商品收藏到订单交易的基本流程。

通过本项目，实践了 Spring Boot 后端开发、MyBatis 数据库操作、
RESTful API 设计、JWT 身份认证、事务管理、并发购买控制、
数据库索引设计及接口测试等技术。

## 十二、后续优化方向

- 开发前端交互页面
- 完善商品图片上传功能
- 增加订单取消功能
- 完善管理员管理功能
- 引入 Redis 缓存
- 完善自动化测试
- 开展更大规模的并发与性能测试

以上内容为后续扩展方向，尚未在当前版本中实现。
