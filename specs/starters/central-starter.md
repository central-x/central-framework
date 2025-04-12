# Central Starter

## 模块概述

- **artifactId**: `central-starter`
- **功能定位**: 基础 starter，定义所有子模块的通用依赖和版本
- **依赖框架**: Spring Boot, central-stdlib, hibernate-validator
- **父模块**: central-starters

## 模块结构

```
central/starter/
├── properties/
│   └── CentralProperties.java    # 基础配置属性类（前缀: central）
├── context/
│   └── GlobalApplicationContext.java  # 全局 ApplicationContext 访问器
└── ability/
    ├── EnablePluglet.java        # 启用插件工厂注解
    └── PlugletConfiguration.java # 插件工厂配置
```

## 核心组件

| 组件                         | 说明                                             |
|----------------------------|------------------------------------------------|
| `GlobalApplicationContext` | 全局 ApplicationContext 访问器，可在任意位置获取 Spring Bean |
| `PlugletFactory`           | 插件工厂，基于 central-stdlib/pluglet 机制              |

## GlobalApplicationContext

全局 ApplicationContext 访问器，支持在非 Spring 管理的对象中获取 Bean。

### 使用方式

```java
// 判断是否已初始化
if(GlobalApplicationContext.isInitialized()){
MyService service = GlobalApplicationContext.getBean(MyService.class);
}
```

### 注意事项

- 需要在 Spring 容器初始化完成后才能使用
- 过度使用会破坏依赖注入的解耦设计，谨慎使用

## Pluglet 插件机制

基于 central-stdlib 的插件机制，支持动态加载和生命周期管理。

### 使用方式

```java

@EnablePluglet
@SpringBootApplication
public class Application { ...
}
```

### 插件开发

插件类需要实现 `central.pluglet.Pluglet` 接口，详情参考 `central-stdlib/pluglet` 包。

## 配置属性

| 属性        | 说明               |
|-----------|------------------|
| `central` | 基础配置前缀（当前为空，扩展用） |
