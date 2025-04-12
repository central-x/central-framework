# Central Starter Identity

## 模块概述

- **artifactId**: `central-starter-identity`
- **功能定位**: 基于 Shiro + JWT 的身份认证模块
- **依赖框架**: Shiro Spring (jakarta), central-starter-webmvc
- **父模块**: central-starters

## 模块结构

```
central/starter/identity/
├── EnableIdentity.java              # 启用注解
├── IdentityProvider.java            # 认证提供者接口（业务实现）
├── IdentityProperties.java          # 配置属性类
├── StarterConfiguration.java        # Spring 配置类
├── exception/
│   ├── UnauthenticatedExceptionHandler.java  # 未认证异常处理
│   └── UnauthorizedExceptionHandler.java    # 未授权异常处理
└── shiro/
    ├── JsonWebToken.java            # JWT Token 实现
    ├── SecurityRealm.java           # Shiro Realm
    ├── ShiroFilter.java             # 请求拦截器
    └── permission/
    └── resolver/
```

## 核心组件

| 组件                     | 说明                                                   |
|------------------------|------------------------------------------------------|
| `IdentityProvider`     | 认证提供者接口，业务实现此接口处理登录、授权、登出                            |
| `StarterConfiguration` | Spring 配置类，配置 SecurityManager、ShiroFilterFactoryBean |
| `ShiroFilter`          | 请求拦截器，从 Cookie/Header/参数提取 JWT 并认证                   |
| `SecurityRealm`        | Shiro Realm，调用 IdentityProvider 完成认证授权               |
| `JsonWebToken`         | Shiro AuthenticationToken 实现，封装 JWT                  |

## 工作原理

```
请求 → ShiroFilter.isAccessAllowed()
         ↓
    JWT 从 Cookie/Header/参数提取
         ↓
    subject.login(JsonWebToken)
         ↓
    SecurityRealm.doGetAuthenticationInfo()
         ↓
    IdentityProvider.onReceiveAuthenticationToken(token) ← 业务实现
         ↓
    SecurityRealm.doGetAuthorizationInfo()
         ↓
    IdentityProvider.onReceiveAuthorizationInfo(token, info) ← 业务实现
```

## 认证流程

1. **请求拦截**: ShiroFilter 拦截所有请求
2. **Token 提取**: 从 Cookie / Header / 参数三处查找 JWT（字段名可配置）
3. **认证**: 调用 IdentityProvider.onReceiveAuthenticationToken() 验证 token
4. **授权**: 调用 IdentityProvider.onReceiveAuthorizationInfo() 获取权限信息
5. **上下文注入**: 将 accountId、admin、supervisor 注入到 RequestAttribute

## 设计特点

1. **无状态认证**: 禁用 Shiro Session，每个请求独立认证
2. **多源 JWT**: 支持从 Cookie、Header、参数获取 token
3. **增强权限注解**: 支持类和方法同时标注权限注解，Shiro 默认只处理方法注解
4. **退出机制**: 支持 /__logout 退出，清除 Cookie

## 使用方式

### 1. 实现 IdentityProvider

```java

@Component
@Primary
public class ApplicationIdentityProvider implements IdentityProvider {

    @Override
    public void onReceiveAuthenticationToken(String token) {
        // 验证 token 有效性，抛出异常则认证失败
    }

    @Override
    public void onReceiveAuthorizationInfo(String token, SimpleAuthorizationInfo info) {
        // 设置权限: info.addStringPermission("user:read");
    }

    @Override
    public void onLogout(String token) {
        // 退出登录时的清理工作
    }
}
```

### 2. 启用模块

```java

@EnableIdentity
@SpringBootApplication
public class Application { ...
}
```

### 3. Controller 中获取用户信息

```java

@GetMapping("/me")
public String me(@RequestAttribute String accountId,
                 @RequestAttribute Boolean admin,
                 @RequestAttribute Boolean supervisor) {
    // accountId: 用户ID
    // admin: 是否系统管理员
    // supervisor: 是否超级管理员
}
```

## 配置属性

| 属性                                 | 说明                | 默认值             |
|------------------------------------|-------------------|-----------------|
| `central.identity.enabled`         | 是否启用认证            | `true`          |
| `central.identity.unauthorizedUrl` | 未登录跳转地址           | （必填，返回 JSON）    |
| `central.identity.forbiddenUrl`    | 无权限跳转地址           | （必填，返回 JSON）    |
| `central.identity.logoutUrl`       | 退出登录路径            | `/__logout`     |
| `central.identity.cookie`          | Cookie/Header/参数名 | `Authorization` |
| `central.identity.verifyInterval`  | 验证间隔（毫秒）          | `5000`          |

## 权限注解

支持 Shiro 标准注解:

- `@RequiresAuthentication` — 需要认证
- `@RequiresGuest` — 需要游客身份
- `@RequiresUser` — 需要已登录用户
- `@RequiresPermissions("xxx")` — 需要指定权限
- `@RequiresRoles("xxx")` — 需要指定角色

**注意**: 类和方法同时标注时，两者权限都会生效（不同于 Shiro 默认行为）。
