# 校园二手交易平台（Campus Market）

## 一、项目简介

校园二手交易平台是一个基于 Spring Boot、MyBatis 和 MySQL
开发的校园二手商品交易后端系统。

系统面向校园用户，提供用户注册、登录、商品发布、商品搜索、
商品收藏、订单创建及订单确认等功能，满足校园闲置物品交易的
基本需求。

项目采用 RESTful API 风格，通过 JWT 实现用户身份认证，
使用 BCrypt 进行密码哈希，并结合 Spring 事务管理、商品状态
控制和数据库索引设计，提高系统的安全性与数据一致性。

## 二、技术栈

| 技术 | 版本 | 用途 |
| --- | --- | --- |
| Java | 17 | 后端开发语言 |
| Spring Boot | 3.2.5 | 后端应用开发框架 |
| MyBatis Spring Boot Starter | 3.0.3 | 数据持久层集成 |
| MySQL | 5.7.26 | 关系型数据库 |
| JJWT | 0.12.6 | JWT 生成与身份认证 |
| Spring Security Crypto | Spring Boot 统一管理 | BCrypt 密码哈希 |
| MySQL Connector/J | Spring Boot 统一管理 | 数据库连接驱动 |
| Maven | Maven Wrapper | 项目构建与依赖管理 |
| Apifox | - | 接口调试与功能测试 |
| Python | - | 并发购买测试 |
| IntelliJ IDEA | - | Java 开发工具 |

## 三、系统功能

### 1. 用户模块

- 用户注册
- 用户登录
- 获取当前用户信息
- JWT 身份认证
- BCrypt 密码哈希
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

```text
campus-market/
├── .mvn/                          Maven Wrapper 配置
├── sql/
│   └── campus_market.sql          数据库初始化脚本
├── src/
│   └── main/
│       ├── java/com/example/demo/
│       │   ├── common/            统一响应与分页封装
│       │   ├── config/            系统配置
│       │   ├── controller/        接口控制层
│       │   ├── dto/               请求数据传输对象
│       │   ├── entity/            数据库实体类
│       │   ├── interceptor/       JWT 身份认证拦截器
│       │   ├── mapper/            数据持久层
│       │   ├── service/           业务逻辑层
│       │   ├── util/              工具类
│       │   ├── vo/                响应数据对象
│       │   └── DemoApplication.java
│       └── resources/
│           └── application.properties
├── .gitattributes                 Git 文件属性配置
├── .gitignore                     Git 文件忽略规则
├── mvnw                           Linux/macOS Maven Wrapper 脚本
├── mvnw.cmd                       Windows Maven Wrapper 脚本
├── pom.xml                        Maven 依赖与构建配置
└── README.md                      项目说明文档
```

## 六、数据库设计

数据库名称：`campus_market`

| 数据表 | 说明 |
| --- | --- |
| t_user | 用户信息表 |
| t_category | 商品分类表 |
| t_product | 商品信息表 |
| t_favorite | 商品收藏表 |
| t_order | 商品订单表 |

### 数据表逻辑关系

- 一个用户可以发布多个商品。
- 一个商品分类可以包含多个商品。
- 一个用户可以收藏多个商品。
- 一个商品可以被多个用户收藏。
- 一个用户可以作为买家或卖家参与多个订单。
- 当前业务规则下，一个商品只允许成功创建一次购买订单。

系统通过业务逻辑校验、数据库唯一索引及事务管理维护数据一致性。

## 七、API 接口设计

系统包含五个业务模块，共 19 个 API 接口。

### 1. 用户模块

| 请求方式 | 接口 | 功能 |
| --- | --- | --- |
| POST | `/api/user/register` | 用户注册 |
| POST | `/api/user/login` | 用户登录 |
| GET | `/api/user/info` | 获取当前用户信息 |

### 2. 商品分类模块

| 请求方式 | 接口 | 功能 |
| --- | --- | --- |
| GET | `/api/category/list` | 查询商品分类 |

### 3. 商品管理模块

| 请求方式 | 接口 | 功能 |
| --- | --- | --- |
| POST | `/api/product/publish` | 发布商品 |
| GET | `/api/product/list` | 查询商品列表 |
| GET | `/api/product/detail/{id}` | 查询商品详情 |
| GET | `/api/product/search` | 搜索与分页查询 |
| PUT | `/api/product/update/{id}` | 修改商品信息 |
| PUT | `/api/product/status/{id}` | 商品上下架 |
| DELETE | `/api/product/delete/{id}` | 删除商品 |

### 4. 商品收藏模块

| 请求方式 | 接口 | 功能 |
| --- | --- | --- |
| POST | `/api/favorite/add` | 添加收藏 |
| DELETE | `/api/favorite/delete/{productId}` | 取消收藏 |
| GET | `/api/favorite/list` | 查询我的收藏 |
| GET | `/api/favorite/check/{productId}` | 检查商品收藏状态 |

### 5. 订单管理模块

| 请求方式 | 接口 | 功能 |
| --- | --- | --- |
| POST | `/api/order/create` | 创建订单 |
| GET | `/api/order/buyer` | 查询买家订单 |
| GET | `/api/order/seller` | 查询卖家订单 |
| PUT | `/api/order/{id}/confirm` | 卖家确认订单 |

### 6. 接口认证说明

需要登录的业务接口通过 JWT 进行身份认证，
客户端需在请求头中携带：

```text
Authorization: Bearer <token>
```

添加收藏和创建订单接口通过请求参数传递 `productId`，
取消收藏和检查收藏状态接口通过路径参数传递 `productId`。

### 7. 统一响应格式

系统通过 Result 封装接口响应，主要包含业务状态码、
提示信息和返回数据。

业务状态码说明：

| 状态码 | 说明 |
| --- | --- |
| 200 | 业务操作成功 |
| 400 | 业务操作失败或参数不合法 |

身份认证失败时，拦截器返回 HTTP 401 状态码。

业务状态码与 HTTP 状态码相互区分，
普通业务校验失败通过统一响应结果返回。

## 八、核心技术与项目亮点

### 1. JWT 身份认证

用户登录成功后，系统生成 JWT，客户端访问需要登录的
接口时，通过请求头携带身份认证信息：

```text
Authorization: Bearer <token>
```

通过自定义 JWT 拦截器统一校验令牌的合法性和有效期，
解析用户 ID，并将用户身份传递至业务层，实现身份认证
与业务逻辑的分离。

### 2. BCrypt 密码哈希

用户注册时使用 BCrypt 对密码进行哈希处理，
数据库不保存用户明文密码。

用户登录时，通过 `PasswordEncoder.matches()`
验证输入密码与数据库中的密码哈希是否匹配，
降低用户密码泄露风险。

### 3. 商品操作权限控制

采用业务层校验与 SQL 条件限制相结合的方式，
对商品修改、删除及上下架操作进行权限控制。

根据 JWT 解析出的用户 ID 校验商品所有权，
防止用户非法操作其他用户发布的商品。

### 4. MyBatis 动态 SQL 与分页查询

使用 MyBatis 动态 SQL 实现关键词模糊搜索、
商品分类筛选及商品状态过滤。

通过 COUNT 查询统计符合条件的商品总数，
结合 LIMIT 实现数据库分页，并使用 PageResult
统一封装分页结果，避免一次性返回大量商品数据。

### 5. Spring 事务管理

订单创建操作通过 Spring 事务管理维护数据一致性。

系统首先通过带有状态条件的 SQL 更新语句抢占商品，
更新成功后再创建订单。

若商品状态更新失败，则直接拒绝购买；
若订单写入失败，则执行事务回滚，恢复商品原有状态。

结合 MySQL InnoDB 存储引擎，实现商品状态更新
与订单创建操作的原子性，维护业务数据的一致性。

### 6. 并发购买控制

针对多个用户同时购买同一商品的场景，
采用基于商品状态的条件更新机制：

```sql
UPDATE t_product
SET status = 1
WHERE id = ?
  AND status = 0;
```

根据 SQL 更新影响行数判断商品抢占是否成功。
只有成功更新商品状态的请求才能继续创建订单，
其他请求直接返回商品不可购买的提示。

结合 Spring 事务管理，防止重复下单及订单创建失败
导致的商品状态异常。

订单创建流程：

```text
用户提交购买请求
        |
        v
校验用户身份与商品信息
        |
        v
校验商品状态及购买权限
        |
        v
执行商品状态条件更新
        |
        v
判断 SQL 更新影响行数
        |
        +-- 更新失败 --> 拒绝购买
        |
        v
创建订单
        |
        +-- 写入失败 --> 事务回滚
        |
        v
返回订单创建成功
```

使用 Python threading 和 requests 进行双用户并发购买测试，
测试结果为一个用户购买成功、另一个用户被业务逻辑拒绝，
数据库最终仅产生一条订单记录。

### 7. 已关联订单的商品保护

商品关联订单后，通过业务层校验与 SQL NOT EXISTS
条件限制商品修改、删除及上下架操作，
避免商品信息变更影响已有交易记录。

### 8. 数据库唯一索引约束

通过数据库唯一索引进一步保证业务数据的合法性：

- 用户名唯一索引：防止重复注册相同用户名。
- 商品分类名称唯一索引：防止分类名称重复。
- 用户 ID 与商品 ID 联合唯一索引：防止重复收藏。
- 订单编号唯一索引：保证订单编号唯一。

### 9. 数据库索引设计与执行计划分析

针对商品分页查询和分类筛选场景建立联合索引：

```sql
CREATE INDEX idx_status_time
ON t_product(status, create_time, id);

CREATE INDEX idx_category_status_time
ON t_product(category_id, status, create_time, id);
```

使用 EXPLAIN 分析 SQL 执行计划，观察索引选择、
查询类型、扫描行数及排序情况。

在当前测试数据下，商品分页查询和分类筛选查询
均实际使用 idx_status_time 索引，未出现全表扫描
和额外文件排序。

分类联合索引已建立，但当前测试中优化器尚未选择该索引。
目前尚未开展大规模数据性能测试。

### 10. 统一接口响应与分层设计

通过 Result 和 PageResult 封装普通接口响应及分页结果，
统一业务状态码、提示信息和返回数据格式。

采用 Controller、Service、Mapper 分层架构，
分离接口处理、业务逻辑与数据库操作，
提高代码的可维护性与可扩展性。

## 九、系统测试

### 1. 功能测试

使用 Apifox 对系统接口进行测试，主要包括：

- 用户注册与登录测试
- JWT 身份认证测试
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

本次测试主要验证并发购买场景下的业务正确性，
不代表系统的大规模高并发处理能力。

## 十、项目启动说明

### 1. 环境准备

- JDK 17
- Maven 或项目自带的 Maven Wrapper
- MySQL 5.7.26（项目开发测试环境）
- IntelliJ IDEA（推荐）
- Apifox（接口测试工具，可选）
- Python 3（并发测试，可选）

### 2. 获取项目

通过 GitHub 下载项目源码，或使用 Git 克隆项目：

```bash
git clone https://github.com/hisusih/campus-market.git
cd campus-market
```

使用 IntelliJ IDEA 打开项目根目录，
等待 Maven 依赖下载完成。

### 3. 初始化数据库

首次部署时，在 MySQL 中创建并选择数据库：

```sql
CREATE DATABASE IF NOT EXISTS campus_market
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE campus_market;
```

随后导入项目中的数据库初始化脚本：

```text
sql/campus_market.sql
```

初始化脚本主要完成以下操作：

- 创建五张业务数据表。
- 建立数据库索引及唯一约束。
- 初始化六种商品分类。

> 注意：初始化脚本包含 DROP TABLE 语句，
> 重复执行会删除已有业务表及其数据。
> 请仅在首次部署或空数据库环境中执行。

### 4. 配置数据库连接

项目配置文件位于：

```text
src/main/resources/application.properties
```

默认数据库连接及 JWT 配置如下：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/campus_market?serverTimezone=Asia/Shanghai&useSSL=false&characterEncoding=UTF-8
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

jwt.secret=${JWT_SECRET}
jwt.expiration=86400000
```

项目通过环境变量读取敏感配置信息，
避免数据库密码和 JWT 密钥直接写入源代码。

JWT 默认有效期为 86400000 毫秒，即 24 小时。

### 5. 配置环境变量

在 IntelliJ IDEA 中打开：

```text
Run → Edit Configurations → Environment variables
```

配置以下环境变量：

| 环境变量 | 说明 |
| --- | --- |
| DB_USERNAME | MySQL 用户名，默认为 root |
| DB_PASSWORD | 本地 MySQL 数据库密码 |
| JWT_SECRET | Base64 编码的 JWT 签名密钥 |

JWT 密钥需要满足实际签名算法的长度要求。

请勿将真实数据库密码、JWT 密钥及用户令牌
上传至公开代码仓库。

### 6. 启动项目

#### 方式一：使用 IntelliJ IDEA

运行 `DemoApplication.java`，启动 Spring Boot 服务。

#### 方式二：使用 Maven Wrapper

在 Windows PowerShell 中配置环境变量：

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="你的数据库密码"
$env:JWT_SECRET="你的Base64编码密钥"
```

进入项目根目录执行：

```powershell
.\mvnw.cmd spring-boot:run
```

项目默认服务地址：

```text
http://localhost:8080
```

### 7. 接口测试

使用 Apifox 配置接口请求，建议按照以下顺序测试：

1. 注册卖家账号和买家账号。
2. 用户登录并获取 JWT。
3. 查询商品分类。
4. 使用卖家账号发布商品。
5. 查询商品列表及商品详情。
6. 商品搜索与分页查询。
7. 使用买家账号添加商品收藏。
8. 使用买家账号创建订单。
9. 使用卖家账号确认订单。

对于需要登录的接口，在请求头中携带：

```text
Authorization: Bearer <token>
```

具体接口路径参见第七章 API 接口设计。

## 十一、项目总结

本项目完成了校园二手交易平台的核心后端业务开发，
实现了从用户认证、商品发布、商品收藏到订单交易的基本流程。

通过本项目，实践了以下后端开发技术：

- Spring Boot 项目开发与分层架构设计。
- MyBatis 数据库操作与动态 SQL。
- RESTful API 接口设计。
- JWT 身份认证与 BCrypt 密码哈希。
- Spring 事务管理与数据一致性维护。
- 基于 SQL 条件更新的并发购买控制。
- MySQL 联合索引设计与 EXPLAIN 执行计划分析。
- Apifox 接口测试与 Python 并发测试。
- GitHub 代码管理与项目文档编写。

当前项目为独立后端服务，主要通过 API 接口完成业务交互，
尚未开发独立的前端页面。

## 十二、后续优化方向

- [ ] 开发前端交互页面
- [ ] 完善商品图片上传功能
- [ ] 增加订单取消功能
- [ ] 完善管理员管理功能
- [ ] 引入 Redis 缓存
- [ ] 完善自动化测试
- [ ] 开展更大规模的并发与性能测试

以上内容为后续扩展方向，尚未在当前版本中实现。
