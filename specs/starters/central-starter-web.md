# Central Starter Web

## 模块概述

- **artifactId**: `central-starter-web`
- **功能定位**: Web 基础支持，提供通用参数解析和查询对象
- **依赖框架**: central-starter
- **父模块**: central-starters

## 模块结构

```
central/starter/web/
├── StarterConfiguration.java      # Spring 配置类
├── converter/
│   └── LongToTimestampConverter.java  # Long 转 Timestamp 转换器
├── param/
│   ├── IdParams.java      # 单 ID 参数
│   ├── IdsParams.java     # 多 ID 参数
│   ├── CodeParams.java    # 单编码参数
│   ├── CodesParams.java   # 多编码参数
│   └── FileParams.java    # 文件参数
└── query/
    ├── Query.java         # 查询基类
    ├── PageQuery.java      # 分页查询
    ├── IdQuery.java        # ID 查询
    ├── IdsQuery.java       # 多 ID 查询
    ├── CodeQuery.java      # 编码查询
    ├── CodesQuery.java     # 多编码查询
    ├── KeywordQuery.java   # 关键词查询
    └── ListQuery.java      # 列表查询
```

## 核心组件

| 组件 | 说明 |
|------|------|
| `LongToTimestampConverter` | 自动将 Long 类型参数转换为 Timestamp |
| `Query` / `PageQuery` | 分页查询基类 |
| 参数/查询类 | 封装常见请求参数 |

## 设计特点

1. **统一参数风格**: 所有查询参数对象统一继承 `Query`
2. **类型转换**: 自动处理 Long 到 Timestamp 的转换
3. **链式调用**: Query 类支持流式 API
