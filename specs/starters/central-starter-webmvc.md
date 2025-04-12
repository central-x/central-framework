# Central Starter Web MVC

## 模块概述

- **artifactId**: `central-starter-webmvc`
- **功能定位**: Spring MVC 增强支持，提供统一响应、异常处理、过滤器
- **依赖框架**: central-starter-web, central-starter
- **父模块**: central-starters

## 模块结构

```
central/starter/webmvc/
├── StarterConfiguration.java     # Spring 配置类
├── WebMvcProperties.java        # 配置属性
├── exception/
│   ├── ExceptionHandler.java   # 异常处理接口
│   ├── JsonExceptionResolver.java  # JSON 异常解析器
│   └── handlers/               # 异常处理器集合
├── filter/
│   ├── UnderlineParameterNameFilter.java  # 下划线参数转换
│   └── WebMvcWrapFilter.java    # 响应包装过滤器
├── interceptor/
│   └── ActionReportInterceptor.java  # 行为报告拦截器
├── render/
│   ├── Render.java             # 渲染接口
│   ├── ErrorRender.java        # 错误渲染
│   ├── FileRender.java         # 文件渲染
│   ├── JsonRender.java         # JSON 渲染
│   ├── RedirectRender.java      # 重定向渲染
│   ├── ResumableFileRender.java # 断点续传文件渲染
│   └── TextRender.java         # 文本渲染
├── servlet/
│   ├── WebMvcRequest.java      # 请求接口
│   ├── WebMvcResponse.java     # 响应接口
│   ├── AttributedHttpServletRequest.java  # 属性请求
│   ├── TenantedHttpServletRequest.java   # 租户请求
│   └── DefaultWebMvcRequest/Response.java
└── view/
    ├── JsonView.java   # JSON 视图
    ├── TextView.java   # 文本视图
    ├── XmlView.java    # XML 视图
    └── ErrorView.java  # 错误视图
```

## 核心组件

| 组件 | 说明 |
|------|------|
| `JsonRender` | 返回 JSON 响应 |
| `WebMvcWrapFilter` | 统一响应格式 `{success, data, message}` |
| `JsonExceptionResolver` | 异常转 JSON 响应 |
| `UnderlineParameterNameFilter` | 下划线参数名自动转驼峰 |
| `ActionReportInterceptor` | 拦截器，记录请求处理信息 |

## 统一响应格式

```json
{
  "success": true,
  "data": { ... },
  "message": "操作成功"
}
```

## 异常处理

自动将以下异常转为 JSON 响应：

| 异常类型 | 说明 |
|---------|------|
| `BindException` | 参数绑定失败 |
| `MethodArgumentNotValidException` | 参数校验失败 |
| `ResponseStatusException` | HTTP 状态异常 |
| `HttpMessageNotReadableException` | 请求体解析失败 |
| `MaxUploadSizeExceededException` | 文件上传超限 |

## Render 使用

```java
// 返回 JSON
new JsonRender(request, response).render(data);

// 返回错误
new ErrorRender(request, response).render("错误信息");

// 重定向
new RedirectRender(request, response).redirect("/new-url");

// 文件下载
new FileRender(request, response).render(file);
```

## 配置属性

| 属性 | 说明 | 默认值 |
|------|------|--------|
| `central.webmvc.wrap.enabled` | 是否启用响应包装 | `true` |
| `central.webmvc.underline.enabled` | 是否启用下划线转驼峰 | `true` |

## 设计特点

1. **统一响应**: 所有响应统一包装为 `{success, data, message}` 格式
2. **异常自动化**: 无需 try-catch，异常自动转 JSON
3. **链式渲染**: Render 接口支持链式调用
4. **租户支持**: `TenantedHttpServletRequest` 自动处理租户上下文
