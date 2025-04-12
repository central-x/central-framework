# Central Starters 规格说明书

## 模块概述

- **版本**: `1.0.x-SNAPSHOT`
- **父模块**: `central-parent`

**模块定位**: 框架层的**通用 Web 处理**模块集合，提供 Spring Boot starters。

**设计原则**: 当 central-studio 等业务模块需要通用 Web 能力时（如 WebFlux、ORM、缓存、GraphQL 等），应将功能下沉到
central-starters，而非在业务模块中重复实现。

**核心依赖**:

- Spring Boot: **3.1.5**
- Spring Cloud: **2022.0.4**
- Java: **17**

## 模块列表

| 模块                           | 功能                |
|------------------------------|-------------------|
| central-starter              | 基础 starter，定义依赖版本 |
| central-starter-web          | Web 基础支持          |
| central-starter-webmvc       | Spring MVC 支持     |
| central-starter-web-reactive | WebFlux 响应式支持     |
| central-starter-orm          | ORM 支持            |
| central-starter-cache        | 缓存支持              |
| central-starter-graphql      | GraphQL 支持        |
| central-starter-graphql-stub | GraphQL 数据代理      |
| central-starter-identity     | 身份认证              |
| central-starter-logging      | 日志                |
| central-starter-probe        | 探针                |
| central-starter-template     | 模板引擎              |
| central-starter-lock         | 分布式锁（预留）          |
| central-starter-event        | 事件处理（预留）          |
| central-starter-test         | 测试支持              |

## 模块规格

| 模块                           | 规格说明书                                      |
|------------------------------|--------------------------------------------|
| central-starter              | `starters/central-starter.md`              |
| central-starter-test         | `starters/central-starter-test.md`         |
| central-starter-web          | `starters/central-starter-web.md`          |
| central-starter-webmvc       | `starters/central-starter-webmvc.md`       |
| central-starter-web-reactive | `starters/central-starter-web-reactive.md` |
| central-starter-orm          | `starters/central-starter-orm.md`          |
| central-starter-cache        | `starters/central-starter-cache.md`        |
| central-starter-graphql      | `starters/central-starter-graphql.md`      |
| central-starter-graphql-stub | `starters/central-starter-graphql-stub.md` |
| central-starter-identity     | `starters/central-starter-identity.md`     |
| central-starter-logging      | `starters/central-starter-logging.md`      |
| central-starter-probe        | `starters/central-starter-probe.md`        |
| central-starter-template     | `starters/central-starter-template.md`     |
| central-starter-lock         | `starters/central-starter-lock.md`         |
| central-starter-event        | `starters/central-starter-event.md`        |

## 设计特点

1. **中文注释**
2. **模块化设计** — 各 starter 职责单一
3. **版本统一管理** — 通过 central-starter 父模块定义依赖版本
