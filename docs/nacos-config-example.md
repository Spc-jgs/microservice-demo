# Nacos 配置示例

> 建议在 Nacos 中维护 `${spring.application.name}.yml`，并使用 `spring.config.import` 拉取。

## user-service.yml

```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/microservice_demo?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: root
infra:
  executor:
    core-pool-size: 6
    max-pool-size: 12
```

## order-service.yml

```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/microservice_demo?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: root
```

## 说明

- Spring Boot 2.4+（含 3.4.x）推荐使用 `application.yml` 中的 `spring.config.import` 引入 Nacos 配置。
- 仅在历史项目或特殊场景下才使用 `bootstrap.yml`。
- 当前脚手架默认不使用 `bootstrap.yml`，避免配置加载链复杂化。
