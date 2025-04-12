# Central Starter Cache

## 模块概述

- **artifactId**: `central-starter-cache`
- **功能定位**: 缓存支持，自研缓存框架（区别于 Spring Cache）
- **依赖框架**: central-starter
- **父模块**: central-starters

## 模块结构

```
central/starter/cache/
├── EnableCaching.java          # 启用缓存注解
├── CacheProperties.java        # 配置属性类
├── StarterConfiguration.java   # Spring 配置类
└── core/
    ├── CacheStorage.java       # 缓存存储接口
    ├── CacheAdvisor.java       # AOP 切面
    ├── CacheProcessor.java     # 缓存处理器
    ├── CacheAccelerator.java   # 缓存加速器
    ├── annotation/
    │   ├── Cacheable.java     # 缓存注解
    │   ├── CacheEvict.java    # 删除缓存注解
    │   ├── CachePut.java      # 更新缓存注解
    │   └── CacheKey.java      # 缓存键注解
    ├── handler/
    │   ├── CacheableProcessor.java  # 缓存处理
    │   ├── CacheEvictProcessor.java # 清除缓存处理
    │   └── InvokeProcessor.java     # 调用处理
    └── impl/
        └── memory/
            └── MemoryStorage.java   # 内存存储实现
```

## 核心组件

| 组件 | 说明 |
|------|------|
| `CacheStorage` | 缓存存储接口，可扩展 Redis 等实现 |
| `MemoryStorage` | 默认内存存储实现 |
| `@Cacheable` | 方法级别缓存注解 |
| `@CacheEvict` | 清除缓存注解 |
| `@CachePut` | 更新缓存注解 |

## 工作原理

```
方法调用 → CacheAdvisor 拦截
         ↓
    根据注解类型选择 Processor
         ↓
    CacheableProcessor: 检查缓存 → 存在则返回 → 不存在则执行 → 保存缓存
    CacheEvictProcessor: 执行方法 → 清除缓存
    CachePutProcessor: 执行方法 → 更新缓存
```

## 缓存键模板

缓存键支持模板语法，上下文中可用：

- `args` — Object[] 方法参数列表
- `method` — Method 方法对象
- `target` — Object 调用目标对象

示例: `"user:${args[0]}"` → `user:123`

## 使用方式

### 启用缓存

```java
@EnableCaching
@SpringBootApplication
public class Application { ... }
```

### 缓存方法结果

```java
@Cacheable(key = "user:${args[0]}", expires = 30 * 60 * 1000L)
public User findById(Long id) {
    // 首次调用执行，之后从缓存返回
}
```

### 清除缓存

```java
@CacheEvict(key = "user:${args[0].id}")
public void updateUser(User user) {
    // 更新后清除缓存
}
```

### 批量清除

```java
@CacheEvict(keys = {
    @CacheKey(expr = "user:${args[0]}"),
    @CacheKey(expr = "users:all")
})
public void deleteUser(Long id) { ... }
```

### 条件缓存

```java
@Cacheable(key = "user:${args[0]}", condition = "${args[1] == true}")
public User findById(Long id, boolean useCache) {
    // 只有 useCache=true 时才缓存
}
```

### 缓存依赖

```java
@Cacheable(key = "user:${args[0]}", dependencies = {"user:list"})
public User findById(Long id) { ... }

// 当 "user:list" 被清除时，此缓存也会被清除
```

## CacheStorage 扩展

实现 `CacheStorage` 接口可扩展其他存储：

```java
@Component
public class RedisStorage implements CacheStorage {
    // 实现 exists, get, put, evict
}
```

## 配置属性

| 属性 | 说明 | 默认值 |
|------|------|--------|
| `central.cache.*` | 缓存配置（当前为空，预留） |

## 设计特点

1. **自研缓存**: 区别于 Spring Cache，有独立的注解和处理器
2. **模板键**: 缓存键支持 `${}` 模板语法
3. **依赖追踪**: 支持缓存依赖，一个缓存可依赖另一个
4. **条件缓存**: 支持条件表达式决定是否缓存
5. **可扩展存储**: 通过 `CacheStorage` 接口支持多种存储后端
