# microservice-demo

一个基于 JDK 17、Spring Boot 3.4.x、Spring Cloud、Spring Cloud Alibaba（Nacos）的 Maven 多模块微服务基础骨架。

## 会话梳理入口

- 基于会话 ID `019cc1ca-1d9f-7473-b3c8-167b88f3b543` 的全景梳理：
  `docs/session-019cc1ca-overview.md`

## 模块职责

- `common`: 公共返回体、异常体系、全局异常处理、常量、工具类、基础 DTO。
- `infrastructure`: 可复用基础设施能力（Feign 透传、线程池等自动配置）。
- `gateway-service`: API 网关统一入口，路由与链路追踪头处理。
- `auth-service`: 认证服务骨架，提供登录示例接口，预留 JWT/RBAC 扩展位。
- `user-service`: 用户服务，提供基础 CRUD。
- `order-service`: 订单服务，提供基础 CRUD，并通过 Feign 调用用户服务。

## 选型说明

数据访问层使用 **MyBatis-Plus**，原因：

1. 对 demo 和学习阶段更高效，基础 CRUD 可快速落地。
2. 保留 SQL 可控性，后续复杂查询可平滑演进。
3. 与分层架构契合，便于后续产品化重构。

## 关键端口

- gateway-service: `8080`
- auth-service: `8081`
- user-service: `8082`
- order-service: `8083`

## 快速启动

1. 启动 Nacos（默认 `127.0.0.1:8848`）。
2. 初始化 MySQL：执行 `docs/sql/init.sql`。
3. 配置环境变量（可选）：
   - `NACOS_SERVER_ADDR`
   - `NACOS_NAMESPACE`
   - `MYSQL_HOST`
   - `MYSQL_PORT`
   - `MYSQL_USERNAME`
   - `MYSQL_PASSWORD`
4. 在项目根目录执行：

```bash
mvn clean package -DskipTests
```

5. 依次启动：`user-service` -> `order-service` -> `auth-service` -> `gateway-service`。

## bootstrap 与 application 说明

- 当前项目采用 `application.yml + spring.config.import`（推荐）。
- `docs/bootstrap-example.yml` 仅作为旧机制参考，不作为默认配置。

## 示例请求

- 通过网关创建用户

```bash
curl -X POST 'http://127.0.0.1:8080/user/api/users' \
  -H 'Content-Type: application/json' \
  -d '{"username":"demo","password":"123456","nickname":"演示用户"}'
```

- 通过网关创建订单

```bash
curl -X POST 'http://127.0.0.1:8080/order/api/orders' \
  -H 'Content-Type: application/json' \
  -d '{"userId":1,"amount":88.50}'
```

- 通过网关登录（mock token）

```bash
curl -X POST 'http://127.0.0.1:8080/auth/api/auth/login' \
  -H 'Content-Type: application/json' \
  -d '{"username":"demo","password":"123456"}'
```

## middleware-lab-service（中间件练习模块）

- 用途：独立练习 Redis、MQ、分布式锁、限流等中间件能力。
- 特性：可单独启动，不依赖其它服务，无鉴权。
- 端口：`8090`
- 健康检查：`GET /actuator/health`
- 练习接口：`GET /lab/ping`

### Nacos 接入开关

默认不启用 Nacos：

```bash
NACOS_ENABLED=false
```

后续需要接入时：

```bash
NACOS_ENABLED=true
NACOS_SERVER_ADDR=127.0.0.1:8848
NACOS_NAMESPACE=public
```
