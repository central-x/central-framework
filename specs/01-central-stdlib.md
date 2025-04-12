# Central Standard Library (central-stdlib)

## 模块概述

- **artifactId**: `central-stdlib`
- **版本**: `1.0.x-SNAPSHOT`
- **父模块**: `central-parent`

**模块定位**: 框架层的**公共工具库**，提供与业务无关的通用 Java 工具类。

**设计原则**: 当 central-studio 等业务模块需要通用工具类时（如字符串处理、加密、SQL 构建等），应将功能下沉到
central-stdlib，而非在业务模块中重复实现。

**核心依赖**:

- Spring Context
- Jakarta Validation
- Jackson
- BouncyCastle
- Reactor Core
- SLF4J
- OkHttp
- HikariCP
- Druid

## 包结构

```
central/
├── lang/           # 核心类型工具 (Assertx, Stringx, Arrayx, Numberx)
├── bean/           # 核心 Bean 接口 (Page, Treeable, CodeValues)
├── util/           # 工具类集合
├── security/       # 安全加解密 (Cipherx, Digestx, Passwordx, Signerx)
├── sql/            # SQL 处理框架
├── pluglet/        # 插件机制
├── io/             # IO 流和文件处理
├── web/            # Web 请求头处理
└── validation/     # 验证相关
```

## 核心包设计

### central.lang — 核心类型工具

- **Assertx** — 断言（mustTrue, mustFalse, requireNotNull, mustEquals）
- **Stringx** — 字符串（HEX/URL 编解码、格式化占位符）
- **Arrayx** — 数组（空判断、Stream 转换）
- **Numberx** — 数字（2-62 进制转换）
- **Comparex** — 比较
- **Exceptionx** — 异常处理

### central.bean — 核心接口

- **Page<T>** — 分页数据结构（data + pager）
- **Treeable<T>** — 树形结构接口（id, parentId, children）
- **CodeValues<V>** — 键值对集合
- **Identifiable** — 可标识接口（getId）
- **Available** — 可用性接口
- **Orderable** — 可排序接口
- **Tenantable** — 租户接口

### central.util — 工具集合

- **Collectionx / Listx / Mapx** — 集合工具
- **Objectx** — 对象工具
- **Convertx** — 类型转换框架（SPI 扩展）
- **Jsonx** — JSON 处理
- **Logx** — 日志工具
- **ULID** — 通用唯一排序标识符

子包: `util.concurrent`（并发）、`util.cache`（缓存）、`util.json`、`util.regex`、`util.shell`

### central.security — 安全加解密

- **Cipherx** — 加解密（RSA, DES, AES, SM1, SM2, SM4）
- **Digestx** — 消息摘要（MD5, SHA 系列, SM3 国密）
- **Passwordx** — 密码处理（SHA256 + 随机盐）
- **Signerx** — 数字签名（RSA, SM2, ECDSA）

### central.sql — SQL 处理框架

- **SqlExecutor** — SQL 执行器接口
- **SqlBuilder** — SQL 构建器接口
- **SqlDialect** — 数据库方言（MySQL, Oracle, PostgreSQL 等）

子包: `sql.builder`（构建器实现）、`sql.query`（查询条件）、`sql.data`（数据实体）、`sql.proxy`（Mapper 代理）

### central.io — IO 处理

- **Filex** — 文件工具（读写、压缩 Zip）
- **IOStreamx** — 流工具（transfer、读行）
- **Resourcex** — 资源处理（classpath/file/http）
- **Imagex** — 图片工具（resize）

## 架构特点

1. **MIT 许可证**
2. **中文注释**
3. **Lombok 广泛使用** — 减少样板代码
4. **不可变设计** — 工具类多为 final class，线程安全
5. **国密算法支持** — SM2, SM3, SM4
6. **多数据库支持** — 通过方言模式支持主流数据库
