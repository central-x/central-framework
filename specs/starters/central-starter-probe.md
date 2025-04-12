# Central Starter Probe

## 模块概述

- **artifactId**: `central-starter-probe`
- **功能定位**: 健康探针和服务探测，支持数据源、Redis、HTTP 等健康检查
- **依赖框架**: central-starter, central-starter-webmvc
- **父模块**: central-starters

## 模块结构

```
central/starter/probe/
├── EnableProbe.java           # 启用探针注解
├── ProbeProperties.java      # 配置属性
├── StarterConfiguration.java # Spring 配置
├── core/
│   ├── ProbeController.java  # 探针控制器
│   ├── ProbeException.java  # 探针异常
│   ├── ProbeRegistrar.java  # 探针注册器
│   ├── authorizer/
│   │   ├── Authorizer.java       # 认证接口
│   │   ├── AuthorizerRegistrar.java
│   │   ├── AuthorizerType.java
│   │   ├── fixed/FixedAuthorizer.java   # 固定认证
│   │   └── jwt/JwtAuthorizer.java      # JWT 认证
│   ├── cache/
│   │   ├── Cache.java           # 缓存接口
│   │   ├── memory/MemoryCache.java   # 内存缓存
│   │   └── none/NoneCache.java
│   └── endpoint/
│       ├── Endpoint.java          # 探针接口
│       ├── EndpointRegistrar.java
│       ├── EndpointType.java
│       ├── datasource/DataSourceEndpoint.java  # 数据源探针
│       ├── host/HostEndpoint.java            # 主机探针
│       ├── http/HttpEndpoint.java            # HTTP 探针
│       └── redis/RedisEndpoint.java          # Redis 探针
└── properties/
    ├── AuthorizerProperties.java
    ├── CacheProperties.java
    └── EndpointProperties.java
```

## 核心组件

| 组件 | 说明 |
|------|------|
| `Endpoint` | 探针执行接口 |
| `ProbeController` | 探针控制器，暴露 `/__probe` 端点 |
| `Authorizer` | 访问认证接口 |
| `Cache` | 探针结果缓存接口 |

## 内置探针

| 探针 | 说明 |
|------|------|
| `DataSourceEndpoint` | 检查数据库连接 |
| `RedisEndpoint` | 检查 Redis 连接 |
| `HttpEndpoint` | 检查外部 HTTP 服务 |
| `HostEndpoint` | 检查主机信息 |

## 使用方式

### 启用探针

```java
@EnableProbe
@SpringBootApplication
public class Application { ... }
```

### 访问探针端点

```
GET /__probe
```

### 自定义探针

```java
@Component
public class CustomEndpoint implements Endpoint {
    @Override
    public void perform() throws ProbeException {
        // 执行检查逻辑
        if (!healthy) {
            throw new ProbeException("服务不健康");
        }
    }
}
```

## 认证

探针端点支持认证：

| 认证类型 | 说明 |
|---------|------|
| `none` | 无认证 |
| `fixed` | 固定令牌 |
| `jwt` | JWT 认证 |

## 缓存

探针结果可缓存，避免频繁执行检查：

```java
@Component
public class MyCache implements Cache {
    // 实现缓存逻辑
}
```

## 配置属性

| 属性 | 说明 | 默认值 |
|------|------|--------|
| `central.probe.authorizer.type` | 认证类型 | `none` |
| `central.probe.cache.type` | 缓存类型 | `memory` |
| `central.probe.endpoints.*` | 各探针配置 | |

## 设计特点

1. **插件化探针**: 通过 `Endpoint` 接口可扩展任意探针
2. **结果缓存**: 支持缓存探针结果，减少检查频率
3. **访问控制**: 灵活的认证机制
4. **统一端点**: `/__probe` 统一暴露所有探针状态
