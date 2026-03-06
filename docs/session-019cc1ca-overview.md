# 项目梳理（基于会话 ID: 019cc1ca-1d9f-7473-b3c8-167b88f3b543）

## 1. 项目定位

这是一个用于学习与演进的 Spring Cloud 微服务脚手架，目标是：

- 提供可运行的多模块基线（网关、认证、用户、订单、公共能力、基础设施）。
- 以最小复杂度先打通调用链，再逐步演进鉴权、可观测、稳定性与中间件能力。

技术基线（根 `pom.xml`）：

- JDK 17
- Spring Boot 3.4.3
- Spring Cloud 2024.0.0
- Spring Cloud Alibaba 2023.0.3.2（Nacos）
- MyBatis-Plus 3.5.10.1
- MySQL 8.x 驱动

## 2. 模块与职责

- `common`：统一返回体、错误码/业务异常、全局异常处理、常量、工具类。
- `infrastructure`：自动配置能力（如 Feign 透传、线程池配置）。
- `gateway-service`：统一入口，基于服务发现转发请求，注入请求链路 ID。
- `auth-service`：登录示例（当前为 mock token），通过 Feign 调用户服务校验用户名。
- `user-service`：用户 CRUD 与内部查询接口。
- `order-service`：订单 CRUD，创建订单前通过 Feign 校验用户是否存在。
- `middleware-lab-service`：中间件实验场（默认可脱离 Nacos 独立启动）。

## 3. 调用链路（当前实现）

```text
Client
  -> gateway-service (:8080)
      -> /auth/**  -> auth-service (:8081) -> Feign -> user-service (:8082)
      -> /user/**  -> user-service (:8082)
      -> /order/** -> order-service (:8083) -> Feign -> user-service (:8082)
```

补充说明：

- 网关 `RequestTraceFilter` 会确保请求头存在 `X-Request-Id`（缺失则自动生成）。
- `auth-service` 当前仅演示登录流程，不校验密码哈希，不签发真实 JWT。
- `middleware-lab-service` 端口 `8090`，示例接口 `GET /lab/ping`。

## 4. 配置与环境约定

Nacos（默认）：

- 地址：`127.0.0.1:8848`
- 命名空间：`public`
- 加载方式：`application.yml + spring.config.import`（非 `bootstrap.yml`）

数据库：

- 库名：`microservice_demo`
- 初始化脚本：`docs/sql/init.sql`
- 关键表：`sys_user`、`biz_order`

常用环境变量：

- `NACOS_SERVER_ADDR`
- `NACOS_NAMESPACE`
- `MYSQL_HOST`
- `MYSQL_PORT`
- `MYSQL_USERNAME`
- `MYSQL_PASSWORD`
- `NACOS_ENABLED`（仅 `middleware-lab-service` 使用，默认 `false`）

## 5. 端口与服务清单

- `gateway-service`: `8080`
- `auth-service`: `8081`
- `user-service`: `8082`
- `order-service`: `8083`
- `middleware-lab-service`: `8090`

## 6. 当前能力边界

已具备：

- 网关统一入口 + 服务发现路由
- 用户/订单基础 CRUD
- 跨服务 Feign 调用（`auth -> user`，`order -> user`）
- 统一异常与返回结构

未完成（需后续演进）：

- 真实认证授权（JWT、刷新、权限模型）
- 数据库迁移管理（Flyway/Liquibase）
- 完整测试体系（单测/集成测试/契约测试）
- 容器化与一键本地编排（Docker Compose/K8s）
- 可观测体系完善（日志聚合、链路追踪、告警）

## 7. 推荐启动顺序（本地）

1. 启动 MySQL 并执行 `docs/sql/init.sql`
2. 启动 Nacos（如需注册配置中心）
3. `mvn clean package -DskipTests`
4. 按顺序启动：
   `user-service -> order-service -> auth-service -> gateway-service`
5. 可选启动：
   `middleware-lab-service`

## 8. 验证最小闭环

1. 创建用户：`POST /user/api/users`
2. 创建订单：`POST /order/api/orders`（验证 `order -> user` 调用）
3. 登录：`POST /auth/api/auth/login`（验证 `auth -> user` 调用）
4. 查看各服务健康检查：`/actuator/health`

---

如果你希望，我可以在这份梳理基础上继续补两项内容：

1. 一份“下一阶段实施清单”（按优先级到具体任务）。
2. 一份“接口清单文档”（含请求/响应示例与错误码约定）。
