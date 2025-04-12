# Central Starter Template

## 模块概述

- **artifactId**: `central-starter-template`
- **功能定位**: 模板引擎支持，基于 Beetl
- **依赖框架**: central-starter, Beetl
- **父模块**: central-starters

## 模块结构

```
central/starter/template/
├── StarterConfiguration.java      # Spring 配置类
├── TemplateProperties.java        # 配置属性类
└── core/
    ├── TemplateRender.java       # 渲染引擎接口
    ├── TemplateContext.java     # 模板上下文
    ├── RenderException.java     # 渲染异常
    └── impl/
        └── beetl/
            ├── BeetlRender.java       # Beetl 实现
            ├── BeetlErrorHandler.java # 错误处理器
            └── fn/
                ├── SHA256.java        # SHA256 函数
                └── Sign.java           # 签名函数
```

## 核心组件

| 组件 | 说明 |
|------|------|
| `TemplateRender` | 模板渲染引擎接口 |
| `BeetlRender` | Beetl 实现，当没有其他 TemplateRender Bean 时自动生效 |
| `TemplateProperties` | 配置属性类 |

## 使用方式

```java
@Autowired
private TemplateRender templateRender;

public String renderTemplate() {
    return templateRender.render("Hello ${name}", Map.of("name", "World"));
}
```

## 内置函数

| 函数 | 说明 |
|------|------|
| `SHA256(string)` | 计算 SHA256 哈希 |
| `Sign(data, key)` | 数据签名 |

## 配置属性

| 属性 | 说明 | 默认值 |
|------|------|--------|
| `central.template.location` | 模板文件路径 | `classpath:central/template` |
| `central.template.contentType` | 响应 Content-Type | `text/html/charset=UTF-8` |

## 设计特点

1. **接口化设计**: `TemplateRender` 是接口，便于扩展其他模板引擎
2. **自动配置**: 当没有其他 `TemplateRender` Bean 时，`BeetlRender` 自动生效
3. **内置函数扩展**: 提供 SHA256、Sign 等常用函数
