# Central Starter Logging

## 模块概述

- **artifactId**: `central-starter-logging`
- **功能定位**: 日志切面和追踪，支持方法调用日志、请求追踪
- **依赖框架**: central-starter, central-starter-webmvc/central-starter-web-reactive
- **父模块**: central-starters

## 模块结构

```
central/starter/logging/
├── EnableLogPoint.java          # 启用日志切面注解
├── LoggingProperties.java       # 配置属性
├── StarterConfiguration.java    # Spring 配置
├── aop/
│   ├── LogAdvisor.java        # 日志切面
│   └── annotation/
│       └── LogPoint.java     # 日志切点注解
├── logback/
│   └── appender/
│       ├── CentralAppender.java    # 日志收集 Appender
│       ├── LogContext.java        # 日志上下文
│       ├── local/LocalAppender.java   # 本地日志
│       ├── http/HttpAppender.java     # HTTP 收集
│       └── rabbit/RabbitAppender.java # RabbitMQ 收集
├── converter/
│   └── SpaceCompositeConverter.java  # 日志格式转换
└── trace/
    ├── servlet/TraceFilter.java      # Servlet 追踪过滤器
    └── reactive/TraceContextHooker.java  # 响应式追踪
```

## 核心组件

| 组件 | 说明 |
|------|------|
| `@LogPoint` | 方法日志切点注解 |
| `LogAdvisor` | AOP 切面，执行日志记录 |
| `TraceFilter` | 请求追踪过滤器，生成 traceId |
| `CentralAppender` | 日志收集 Appender，支持多种输出 |

## 使用方式

### 启用日志切面

```java
@EnableLogPoint
@SpringBootApplication
public class Application { ... }
```

### 标注方法

```java
@LogPoint(level = LogLevel.INFO)
public void myMethod(String arg) {
    // 方法执行后自动记录日志
}
```

## 日志收集

支持多种日志收集方式：

| Appender | 说明 |
|----------|------|
| `LocalAppender` | 本地文件 |
| `HttpAppender` | HTTP 上报到收集服务 |
| `RabbitAppender` | RabbitMQ 消息队列 |

## 请求追踪

`TraceFilter` 自动为每个请求生成 traceId，可通过日志上下文获取：

```java
LogContext.getTraceId(); // 获取当前请求的 traceId
```

## 配置属性

| 属性 | 说明 | 默认值 |
|------|------|--------|
| `central.logging.trace.enabled` | 是否启用请求追踪 | `true` |
| `central.logging.appenders.*` | Appender 配置 | |

## 设计特点

1. **AOP 日志**: 通过 `@LogPoint` 注解自动记录方法调用
2. **多 Appender**: 支持本地、HTTP、RabbitMQ 等多种收集方式
3. **请求追踪**: traceId 贯穿整个请求生命周期
4. **响应式支持**: WebFlux 版本的追踪过滤器
