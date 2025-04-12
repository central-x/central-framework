# Central Starter GraphQL Stub

## 模块概述

- **artifactId**: `central-starter-graphql-stub`
- **功能定位**: GraphQL 数据代理，支持 RPC 调用远程 Provider 获取数据
- **依赖框架**: central-starter, central-starter-web
- **父模块**: central-starters

## 模块结构

```
central/starter/graphql/stub/
├── EnableGraphQLStub.java        # 启用 GraphQL 代理注解
├── GraphQLRequest.java          # GraphQL 请求
├── ModifiableProvider.java      # 可修改的 Provider 接口
├── Provider.java               # Provider 接口（数据操作）
├── ProviderClient.java         # Provider 客户端
├── StarterConfiguration.java    # Spring 配置
├── annotation/
│   ├── BodyPath.java         # Body 路径注解
│   └── GraphQLStub.java     # Stub 标注注解
└── core/
    ├── ProviderFactoryBean.java   # Provider 工厂
    ├── ProviderStubProxy.java     # Provider 代理
    └── ProviderStubRegistrar.java # Provider 注册器
```

## 核心组件

| 组件                  | 说明                                 |
|---------------------|------------------------------------|
| `Provider`          | 数据操作接口（findById, insert, delete 等） |
| `ProviderClient`    | 调用远程 Provider 的客户端                 |
| `ProviderStubProxy` | Provider 动态代理，RPC 调用远程服务           |
| `@GraphQLStub`      | 标注类为 GraphQL Stub                  |

## Provider 接口

```java
public interface Provider<Data extends Entity, Input extends Serializable> {
    Data findById(String id);

    List<Data> findByIds(List<String> ids);

    List<Data> findBy(Long limit, Long offset, Conditions<Data> conditions, Orders<Data> orders);

    Page<Data> pageBy(long pageIndex, long pageSize, Conditions<Data> conditions, Orders<Data> orders);

    Long countBy(Conditions<Data> conditions);

    Data insert(Input input, String operator);

    List<Data> insertBatch(List<Input> inputs, String operator);

    Long deleteByIds(List<String> ids);

    Long deleteBy(Conditions<Data> conditions);
}
```

## 工作原理

```
GraphQL Query
    ↓
GraphQL Executor
    ↓
ProviderStubProxy (RPC 调用)
    ↓
ProviderClient
    ↓
Remote Provider Service
```

## 使用方式

### 定义 Stub

```java

@GraphQLStub(url = "http://remote-service/graphql")
public interface UserProvider extends Provider<User, UserInput> {
}
```

### 注入使用

```java

@Autowired
private UserProvider userProvider;

public User findUser(String id) {
    return userProvider.findById(id);
}
```

## 远程调用

`ProviderClient` 封装了远程调用逻辑：

- 自动处理租户上下文
- 支持批量操作优化
- 异常转换

## 设计特点

1. **接口代理**: 通过动态代理实现 RPC 调用
2. **统一接口**: 类似 Repository 的数据操作接口
3. **租户支持**: 自动处理多租户上下文
4. **批量优化**: 支持批量查询减少 RPC 次数
