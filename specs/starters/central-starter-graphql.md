# Central Starter GraphQL

## 模块概述

- **artifactId**: `central-starter-graphql`
- **功能定位**: GraphQL 服务支持，基于 graphql-java
- **依赖框架**: central-starter, central-starter-webmvc
- **父模块**: central-starters

## 模块结构

```
central/starter/graphql/
├── EnableGraphQL.java          # 启用 GraphQL 注解
├── GraphQLConfigurer.java     # GraphQL 配置接口
├── GraphQLController.java     # GraphQL 控制器
├── GraphQLProperties.java     # 配置属性
├── GraphQLRequest.java       # GraphQL 请求
├── StarterConfiguration.java  # Spring 配置
├── annotation/
│   ├── GraphQLBatchLoader.java  # 批量加载器
│   ├── GraphQLFetcher.java      # 数据获取器
│   ├── GraphQLGetter.java       # 属性获取器
│   ├── GraphQLSchema.java      # Schema 定义
│   └── GraphQLType.java        # 类型定义
└── core/
    ├── ExceptionHandleChain.java  # 异常处理链
    ├── ExceptionHandler.java     # 异常处理器
    ├── GraphQLExecutor.java      # GraphQL 执行器
    ├── GraphQLExecutorFactory.java
    ├── LoaderRegistry.java        # 加载器注册
    ├── Scalars.java             # 标量类型
    ├── exception/
    │   ├── FallbackHandler.java
    │   └── ResponseStatusExceptionHandler.java
    ├── fetcher/
    │   ├── BatchLoader.java    # 批量加载器
    │   └── SourceFetcher.java  # Source 获取器
    ├── resolver/
    │   ├── GraphQLBeanParameterResolver.java  # Bean 参数解析
    │   ├── RequestAttributeParameterResolver.java
    │   ├── RequestHeaderParameterResolver.java
    │   ├── RequestParamParameterResolver.java
    │   └── SpringBeanParameterResolver.java
    └── source/
        ├── GraphQLSource.java  # Schema 源
        ├── Source.java
        ├── SpringSource.java   # Spring Bean Schema 源
        └── StaticSource.java   # 静态 Schema 源
```

## 核心组件

| 组件                  | 说明                         |
|---------------------|----------------------------|
| `EnableGraphQL`     | 启用 GraphQL 服务              |
| `GraphQLController` | GraphQL HTTP 端点 `/graphql` |
| `GraphQLExecutor`   | GraphQL 查询执行器              |
| `@GraphQLFetcher`   | 标注数据获取方法                   |
| `@GraphQLGetter`    | 标注类型属性                     |

## 使用方式

### 启用 GraphQL

```java

@EnableGraphQL
@SpringBootApplication
public class Application { ...
}
```

### 定义 Schema

```java

@Component
@GraphQLSchema
public class MySchema implements GraphQLSource {
    @GraphQLFetcher
    public User findUser(@Arg Long id) {
        return userService.findById(id);
    }
}
```

### 定义 Query

```java

@Component
public class Query implements GraphQLSource {
    @GraphQLFetcher
    public List<User> users() {
        return userService.findAll();
    }
}
```

### 定义 Mutation

```java

@Component
public class Mutation implements GraphQLSource {
    @GraphQLFetcher
    public User createUser(@Arg UserInput input) {
        return userService.create(input);
    }
}
```

## 参数解析器

支持从多种来源解析 GraphQL 参数：

| 解析器                                 | 说明           |
|-------------------------------------|--------------|
| `RequestParamParameterResolver`     | 请求参数         |
| `RequestHeaderParameterResolver`    | 请求头          |
| `RequestAttributeParameterResolver` | 请求属性         |
| `SpringBeanParameterResolver`       | Spring Bean  |
| `GraphQLBeanParameterResolver`      | GraphQL Bean |

## 异常处理

异常处理链，按顺序执行：

```java

@Component
public class MyExceptionHandler implements ExceptionHandler {
    @Override
    public boolean supports(Exception ex) {
        return ex instanceof MyException;
    }

    @Override
    public GraphQLError handle(Exception ex) {
        return new MyError(ex.getMessage());
    }
}
```

## 配置属性

| 属性                        | 说明         | 默认值        |
|---------------------------|------------|------------|
| `central.graphql.enabled` | 是否启用       | `true`     |
| `central.graphql.path`    | GraphQL 端点 | `/graphql` |

## 设计特点

1. **注解驱动**: 通过注解定义 Schema，无需 SDL
2. **参数解析**: 灵活的参数来源，支持 Spring 注解
3. **批量加载**: 支持 `@GraphQLBatchLoader` 批量加载关联数据
4. **异常链**: 可扩展的异常处理机制
