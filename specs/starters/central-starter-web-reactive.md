# Central Starter Web Reactive

## 模块概述

- **artifactId**: `central-starter-web-reactive`
- **功能定位**: WebFlux 响应式支持，提供异常处理和渲染
- **依赖框架**: central-starter-web, central-starter
- **父模块**: central-starters

## 模块结构

```
central/starter/web/reactive/
├── StarterConfiguration.java     # Spring 配置类
├── ContextFilter.java           # 上下文过滤器
├── exception/
│   ├── ExceptionHandler.java    # 异常处理接口
│   └── handler/
│       ├── ConnectExceptionHandler.java        # 连接异常
│       ├── FallbackHandler.java                # 降级处理
│       ├── ResponseStatusExceptionHandler.java # 状态异常
│       └── WebExchangeBindExceptionHandler.java # 参数绑定异常
├── extension/
│   └── ServerWebExchangex.java  # ServerWebExchange 扩展
├── http/
│   └── RemoteAddressResolver.java # 远程地址解析器
├── render/
│   ├── Render.java             # 渲染接口
│   ├── ErrorRender.java        # 错误渲染
│   └── RedirectRender.java     # 重定向渲染
└── support/
    └── resolver/
        ├── DefaultRemoteAddressResolver.java    # 默认实现
        ├── ProxyRemoteAddressResolver.java     # 代理地址解析
        └── XForwardedRemoteAddressResolver.java # X-Forwarded 解析
```

## 核心组件

| 组件                      | 说明                     |
|-------------------------|------------------------|
| `ContextFilter`         | 请求上下文过滤器               |
| `ExceptionHandler`      | 响应式异常处理接口              |
| `ServerWebExchangex`    | ServerWebExchange 扩展工具 |
| `RemoteAddressResolver` | 远程地址解析器，支持代理头          |

## RemoteAddressResolver

解析真实客户端 IP，支持代理场景：

| 实现                                | 说明                    |
|-----------------------------------|-----------------------|
| `DefaultRemoteAddressResolver`    | 从连接信息获取               |
| `XForwardedRemoteAddressResolver` | 从 X-Forwarded-For 头获取 |
| `ProxyRemoteAddressResolver`      | 从 Proxy 头获取           |

## 异常处理

WebFlux 版本的异常处理，与 webmvc 类似：

```java
// 使用 ErrorRender
new ErrorRender(exchange).

render("错误信息").

subscribe();
```

## ContextFilter

自动处理请求上下文，包括：

- 请求开始时间
- 请求 ID 追踪
- 上下文属性传递

## 设计特点

1. **响应式**: 全部使用 Mono/Flux 异步处理
2. **代理支持**: 多种方式解析真实客户端 IP
3. **统一异常**: 类似 webmvc 的异常处理机制
