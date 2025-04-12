# Central Framework

本仓库是 CentralX 的 Java 工具框架。

## 模块

- `central-stdlib/` — 公共工具类（字符串处理、加密、SQL构建等）
- `central-starters/` — Spring Boot starters（WebFlux、ORM、缓存、GraphQL等）
    - `central-starter/` — 基础 starter
    - `central-starter-cache/` — 缓存支持
    - `central-starter-event/` — 事件处理
    - `central-starter-graphql/` — GraphQL 支持
    - `central-starter-identity/` — 身份认证
    - `central-starter-lock/` — 分布式锁
    - `central-starter-logging/` — 日志
    - `central-starter-orm/` — ORM 支持
    - `central-starter-probe/` — 探针
    - `central-starter-template/` — 模板引擎
    - `central-starter-test/` — 测试支持
    - `central-starter-web/` — Web 基础
    - `central-starter-web-reactive/` — WebFlux 响应式
    - `central-starter-webmvc/` — Spring MVC

## 构建命令

```bash
# 编译
mvn compile

# 打包
mvn package

# 测试
mvn test

# 编译指定模块（含依赖）
mvn compile -am -pl central-stdlib

# 安装到本地
mvn install
```

## 模块规格

开发前应先阅读 `specs/` 中对应的规格说明书：

| 模块               | 规格说明书                          |
|------------------|--------------------------------|
| central-stdlib   | `specs/01-central-stdlib.md`   |
| central-starters | `specs/starters/`              |

### 规格文档工作流

**修改代码前：**
1. 先阅读对应模块的规格文档（`specs/`）
2. 理解模块的设计目标和边界约束

**修改代码后：**
1. 如果代码变更影响模块职责、边界、设计原则，必须同步更新规格文档
2. 规格文档位于 `specs/` 目录

## 关键配置

- Java: **17**
- 静态分析: **Qodana**（见 `qodana.yaml`）

## 注意事项

- 代码注释使用**中文**
- 修改完代码后，不要自动提交 Git
