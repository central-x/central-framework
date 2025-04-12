# Central Starter ORM

## 模块概述

- **artifactId**: `central-starter-orm`
- **功能定位**: ORM 框架支持，基于 central-stdlib/sql
- **依赖框架**: central-starter, central-stdlib/sql, HikariCP/Druid
- **父模块**: central-starters

## 模块结构

```
central/starter/orm/
├── EnableOrm.java              # 启用 ORM 注解
├── StarterConfiguration.java   # Spring 配置类
├── SqlExecutorConfigurer.java  # SqlExecutor 配置接口
├── core/
│   ├── MapperRegistrar.java    # Mapper 扫描注册器
│   └── MapperFactoryBean.java  # Mapper FactoryBean
└── properties/
    ├── OrmProperties.java      # ORM 配置属性
    ├── DataSourceProperties.java # 数据源配置
    └── MigrationProperties.java # 迁移配置
```

## 核心组件

| 组件                      | 说明                        |
|-------------------------|---------------------------|
| `EnableOrm`             | 启用 ORM，指定 Mapper 扫描包      |
| `StarterConfiguration`  | 配置 DataSource、SqlExecutor |
| `MapperRegistrar`       | 扫描并注册 Mapper 接口           |
| `MapperFactoryBean`     | Mapper 代理工厂               |
| `SqlExecutorConfigurer` | SqlExecutor 配置接口，业务可自定义   |

## 工作原理

```
@EnableOrm(packages = "com.example.mapper")
         ↓
MapperRegistrar 扫描指定包下的 Mapper 接口
         ↓
MapperFactoryBean 为每个 Mapper 创建代理对象
         ↓
代理对象使用 SqlExecutor 执行 SQL
```

## 数据源自动配置

| DataSource 类型 | 条件                                                                  |
|---------------|---------------------------------------------------------------------|
| HikariCP      | `spring.datasource.type` 未指定或为 `com.zaxxer.hikari.HikariDataSource` |
| Druid         | `spring.datasource.type` 为 `com.alibaba.druid.pool.DruidDataSource` |

## 使用方式

### 1. 定义 Entity

```java
public class AccountEntity {
    private Long id;
    private String username;
    private String password;
    // getters/setters
}
```

### 2. 定义 Mapper

```java

@Repository
public interface AccountMapper extends Mapper<AccountEntity> {
    // 继承基础 CRUD
}
```

### 3. 启用 ORM

```java

@EnableOrm(packages = "com.example.mapper")
@SpringBootApplication
public class Application {
    ...
}
```

### 4. 注入使用

```java

@Autowired
private AccountMapper accountMapper;

public AccountEntity findById(Long id) {
    return accountMapper.findById(id);
}
```

## 自定义 SqlExecutor

实现 `SqlExecutorConfigurer` 接口来自定义 SqlExecutor 配置：

```java

@Component
public class CustomExecutorConfigurer implements SqlExecutorConfigurer {
    @Override
    public SqlSource getSource() {
        // 自定义数据源配置
    }
}
```

## 配置属性

| 属性                        | 说明              |
|---------------------------|-----------------|
| `central.orm.*`           | ORM 配置（当前为空，预留） |
| `central.orm.migration.*` | 数据库迁移配置         |
| `spring.datasource.*`     | 数据源配置           |

## 设计特点

1. **自动数据源**: 根据类型自动选择 HikariCP 或 Druid
2. **Mapper 扫描**: 类似 MyBatis，自动扫描并注册 Mapper
3. **SqlDialect 自动识别**: 根据 `spring.datasource.url` 自动识别数据库类型
4. **可扩展**: 通过 `SqlExecutorConfigurer` 自定义执行器配置
