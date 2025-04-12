# Central Starter Test

## 模块概述

- **artifactId**: `central-starter-test`
- **功能定位**: 测试支持模块，提供测试工具类
- **依赖框架**: central-starter, spring-boot-starter-test, jakarta.servlet-api
- **父模块**: central-starters

## 模块结构

```
central/starter/test/
├── StarterConfiguration.java   # Spring 配置类（空）
├── cookie/
│   ├── EnableCookieStore.java # 启用 Cookie Store 注解
│   └── CookieStore.java       # Cookie 管理工具
```

## 核心组件

| 组件            | 说明                               |
|---------------|----------------------------------|
| `CookieStore` | 测试时自动管理 Cookie，自动从响应头提取并在下个请求时附加 |

## CookieStore

用于解决集成测试中的会话问题。在测试时自动保存和发送 Cookie。

### 工作流程

1. 发起请求后，调用 `cookieStore.put(uri, response)` 保存 Cookie
2. 下次请求前，调用 `cookieStore.getCookies(uri)` 获取需要发送的 Cookie
3. 将 Cookie 附加到新请求中

### 使用方式

```java

@EnableCookieStore
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class MyIntegrationTest {

    @Autowired
    private CookieStore cookieStore;

    @Test
    public void testSession() throws IOException {
        // 第一次登录
        var response = restTemplate.postForEntity("/login", loginRequest, String.class);
        cookieStore.put("http://localhost:8080", response.getHeaders());

        // 后续请求自动携带 Cookie
        var cookies = cookieStore.getCookies("http://localhost:8080");
        // 将 cookies 设置到请求头中
    }
}
```

## 依赖说明

此模块依赖 `central-starter`，包含基础配置和 central-stdlib 工具类。
