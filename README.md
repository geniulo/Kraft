<div align="center">

# Kraft

**基于 Spring AI 2.x 与 Spring Boot 4.x 的企业级 Java Agent 引擎**

让每一个 JavaEE 企业项目，都能快速接入一个可控、可观测、可二开的智能体。

![Java](https://img.shields.io/badge/Java-21-orange)

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-6DB33F)

![Spring AI](https://img.shields.io/badge/Spring%20AI-2.x-6DB33F)

![License](https://img.shields.io/badge/license-Apache--2.0-blue)

</div>

---

## 这是什么

**Kraft**（德语：力量、工艺）是一个面向企业级 Java 应用的 Agent 基础框架。它把模型接入、工具调用、MCP、安全围栏、人工审批、RAG 知识库等能力收拢到一套统一的工程底座里，业务系统只需要按自己的场景做**扩展和配置**，而不是从零搭一套 Agent 基础设施。

一句话：**Kraft 不是又一个聊天机器人框架，而是让老牌 JavaEE 项目长出 Agent 能力的那层地基。**

## 为什么做 Kraft

企业里做 Agent，难点通常不在“调通大模型”：

- 每家都有自己的**模型供应商**，甚至要同时对接多家，还涉及配额、降级和成本核算；
- 现有系统有**大量存量业务方法**，需要安全地暴露给模型调用，而不是新写一堆接口；
- 安全与合规部门一定会问：**模型说错话怎么办？越权调用怎么办？删数据之前谁点了头？**
- Java 团队更熟悉 Spring 生态，希望用 `starter`、配置文件和 Bean 扩展来落地，而不是引入一套陌生的运行时。

Kraft 就是把这些共性问题的答案固化下来，让二开团队只关注自己的业务。

## 核心能力

| 能力                  | 说明                                                                                                | 状态     |
| ------------------- | ------------------------------------------------------------------------------------------------- | ------ |
| **LLM Gateway**     | 统一接入 OpenAI / Anthropic / DeepSeek / 通义千问 / Ollama 等模型；按租户、场景做路由、熔断、限流与降级；统一记录 token 用量与成本；密钥集中托管 | ✅ 基础版  |
| **Tool 工具调用**       | 基于 Spring AI `@Tool` 的注解式工具声明，统一注册、参数校验、权限校验、超时与幂等控制，支持同步与异步执行                                    | ✅ 基础版  |
| **MCP 能力**          | 作为 MCP Client 接入外部 MCP 服务（stdio / SSE / Streamable HTTP），也可将内部工具以 MCP Server 形式对外暴露               | ✅ 基础版  |
| **安全围栏 Guardrails** | 输入/输出内容审查、敏感信息识别与脱敏、提示词注入防护、工具级权限与参数约束、危险操作拦截；可插拔规则链                                              | ✅ 基础版  |
| **人工干预 HITL**       | Agent 关键步骤（写操作、外部调用、高金额变更）可挂起并等待人工审批，支持审批后继续执行、拒绝或改写参数；会话可持久化与恢复                                  | ✅ 基础版  |
| **RAG 知识库**         | 文档解析、切分、向量化、混合检索、重排与引用溯源，通用知识库能力                                                                  | 🚧 迭代中 |
| **可观测性**            | 每次会话、每轮推理、每次工具调用都有 trace 与指标，基于 Micrometer / OpenTelemetry，便于接入现有监控体系                             | ✅ 基础版  |

## 架构总览

```mermaid
flowchart TB
    subgraph App["企业 Java 应用（二开层）"]
        A1[业务系统 / 管理后台]
        A2[自定义 Tool / Skill]
        A3[审批与权限策略]
    end

    subgraph Kraft["Kraft Agent Engine"]
        G[LLM Gateway<br/>路由 · 限流 · 降级 · 计费]
        C[Agent Runtime<br/>规划 · 执行 · 记忆]
        T[Tool Registry]
        M[MCP Client / Server]
        F[Guardrails 围栏]
        H[HITL 人工干预]
        R[RAG 检索增强]
        O[可观测性]
    end

    subgraph Infra["基础设施"]
        L[大模型服务]
        V[(向量库)]
        D[(业务数据库 / 缓存)]
        X[外部 MCP 服务]
    end

    App --> F --> C
    C --> G --> L
    C --> T
    C --> R --> V
    T --> D
    C --> M --> X
    C --> H
    C --> O
    H -.审批回调.-> App
```

## 技术栈

- **语言**：Java 21（LTS）
- **框架**：Spring Boot 4.x、Spring AI 2.x、Spring Framework 7
- **构建**：Maven 3.9+（多模块）
- **数据与集成**：JDBC、Redis（可选）、向量数据库（可插拔）
- **架构约束**：核心模块保持与具体宿主解耦，通过 Spring Boot Starter 自动装配

> 版本对应：Spring AI 2.x 面向 Spring Boot 4.x；Spring Boot 4 的最低 Java 要求为 17，Kraft 选择以 Java 21 作为基线。

## 快速开始

> Kraft 目前处于早期开发阶段，尚未发布到 Maven Central。请先从源码构建本地版本。

### 1. 构建

```bash
git clone https://github.com/geniulo/Kraft.git
cd Kraft
./mvnw clean install -DskipTests
```

### 2. 引入依赖

```xml
<properties>
    <java.version>21</java.version>
    <spring-ai.version>2.0.2</spring-ai.version>
    <kraft.version>0.1.0-SNAPSHOT</kraft.version>
</properties>

<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.ai</groupId>
            <artifactId>spring-ai-bom</artifactId>
            <version>${spring-ai.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <dependency>
        <groupId>io.github.geniulo</groupId>
        <artifactId>kraft-spring-boot-starter</artifactId>
        <version>${kraft.version}</version>
    </dependency>
    <dependency>
        <groupId>org.springframework.ai</groupId>
        <artifactId>spring-ai-starter-model-openai</artifactId>
    </dependency>
</dependencies>
```

### 3. 配置

```yaml
kraft:
  agent:
    default-model: deepseek-chat
    guardrails:
      enabled: true
      pii-masking: true
      injection-detect: true
    hitl:
      enabled: true
      require-approval: [WRITE_DB, SEND_EMAIL, PAYMENT]   # 按工具风险等级拦截
    memory:
      type: window
      max-messages: 20

  gateway:
    providers:
      deepseek:
        base-url: https://api.deepseek.com
        api-key: ${DEEPSEEK_API_KEY}
        models: [deepseek-chat, deepseek-reasoner]
      openai:
        api-key: ${OPENAI_API_KEY}
        models: [gpt-4.1]
    routing:
      - when: "tenant == 'vip'"
        target: openai
      - default: deepseek

spring:
  ai:
    mcp:
      client:
        stdio:
          connections:
            filesystem:
              command: npx
              args: ["-y", "@modelcontextprotocol/server-filesystem", "/data"]
```

### 4. 声明一个工具

```java
@Component
public class OrderTools {

    private final OrderService orderService;

    public OrderTools(OrderService orderService) {
        this.orderService = orderService;
    }

    @Tool(description = "根据订单号查询订单当前状态", risk = Risk.READ)
    public OrderStatus queryOrder(@ToolParam(description = "订单号") Long orderId) {
        return orderService.queryStatus(orderId);
    }

    @Tool(description = "取消指定订单", risk = Risk.WRITE)
    public CancelResult cancelOrder(@ToolParam(description = "订单号") Long orderId,
                                    @ToolParam(description = "取消原因") String reason) {
        return orderService.cancel(orderId, reason);
    }
}
```

### 5. 运行 Agent

```java
@RestController
@RequestMapping("/api/agent")
public class AgentController {

    private final KraftAgent agent;

    public AgentController(KraftAgent agent) {
        this.agent = agent;
    }

    @PostMapping("/chat")
    public AgentReply chat(@RequestHeader("X-Session-Id") String sessionId,
                           @RequestBody ChatRequest request) {
        return agent.chat(sessionId, request.message());
    }
}
```

一次典型对话在 Kraft 中的流转：

```text
用户: 帮我查下订单 42 的状态，如果还没发货就取消掉
  ✓ Guardrails  输入检查通过
  ✓ Agent       调用工具 queryOrder(42) → 已发货
  ✓ Guardrails  输出检查通过
  ⏸ HITL        cancelOrder 属于 WRITE 风险，已创建审批单 #A-1024
回复: 订单 42 当前已发货。取消操作需要人工审批，审批单号 A-1024，通过后我会继续处理。
```

## 能力详解

### LLM Gateway

- 统一 `ChatModel` 适配层，屏蔽各家 API 差异；兼容 Spring AI 2.x 的所有模型 starter。
- 路由、降级、限流：[docs/gateway.md](docs/gateway.md)
- 用量与成本核算：[docs/observability.md](docs/observability.md)

### MCP

- 作为 **MCP Client**：自动发现外部 MCP 工具并注册到 `ToolRegistry`，在围栏中按风险等级统一管控。
- 作为 **MCP Server**：把内部工具、资源、提示模板以 MCP 协议暴露给其他 Agent 或 IDE。
- 传输方式支持 stdio、SSE、Streamable HTTP；详细配置见 [docs/mcp.md](docs/mcp.md)。

### 安全围栏与人工干预

Kraft 把“安全”做成两条互补的防线：

1. **自动围栏**：规则 + 模型审查结合，在输入、模型输出、工具调用、工具返回四个节点做检查；命中高风险动作直接拦截或转人工。
2. **人工干预**：被标记为 `WRITE` / `DANGEROUS` 的工具调用不会直接执行，而是生成待审批任务；审批通过后从检查点恢复执行，也可以拒绝或修改参数。

扩展自己的围栏规则只需实现一个接口并注册为 Bean：

```java
@Component
public class MySensitiveDataRule implements GuardrailRule {
    @Override
    public GuardrailResult check(GuardrailContext ctx) {
        return ctx.content().contains("内部项目代号")
            ? GuardrailResult.block("检测到敏感项目信息")
            : GuardrailResult.pass();
    }
}
```

### RAG 知识库（迭代中）

规划中的能力：文档接入管道（PDF / Word / Markdown / 网页）、可配置切分策略、向量库与 Embedding 模型插拔、混合检索与重排、引用溯源。欢迎在 Issue 中提出你所在企业的实际场景。

## 项目结构

```text
Kraft/
├── kraft-dependencies/          # 统一依赖与版本管理（BOM）
├── kraft-core/                  # Agent 运行时、会话、记忆、上下文
├── kraft-gateway/               # LLM Gateway：路由、限流、降级、计费
├── kraft-tools/                 # 工具注册、参数校验、权限与幂等
├── kraft-mcp/                   # MCP Client / Server 适配
├── kraft-guardrails/            # 安全围栏规则链
├── kraft-hitl/                  # 人工审批、挂起与恢复
├── kraft-rag/                   # 知识库与检索增强（迭代中）
├── kraft-observability/         # 指标、追踪与审计日志
├── kraft-spring-boot-starter/   # Spring Boot 自动装配入口
├── kraft-examples/              # 示例工程
└── docs/                        # 文档
```

## 面向二次开发的设计

Kraft 的目标是“拿来即用、按需改造”，因此所有关键环节都预留了扩展点：

| 扩展点     | 接口 / 方式                                  | 典型用途         |
| ------- | ---------------------------------------- | ------------ |
| 自定义工具   | `@Tool` 注解或实现 `KraftTool`                | 暴露存量业务方法     |
| 模型供应商   | 实现 `ModelProvider` 或复用 Spring AI starter | 接入私有化模型      |
| 路由与降级策略 | `RoutingPolicy` Bean                     | 按租户 / 场景分流   |
| 围栏规则    | `GuardrailRule` 接口                       | 企业内部合规检查     |
| 审批处理    | `ApprovalHandler` 接口                     | 对接 OA / 工单系统 |
| 检索器     | `Retriever` 接口                           | 对接自有知识库      |
| 会话存储    | `SessionStore` 接口                        | 落库、集群共享      |

## Roadmap

- [x] v0.1 —— 核心 Agent 循环、LLM Gateway 基础版、`@Tool` 工具注册
- [x] v0.2 —— MCP Client / Server、基础围栏、人工审批挂起与恢复
- [ ] v0.3 —— RAG 知识库通用能力：文档管道、混合检索、引用溯源
- [ ] v0.4 —— 多 Agent 编排与任务计划
- [ ] v0.5 —— 管理控制台：会话回放、审批中心、用量看板
- [ ] v1.0 —— API 稳定、完整文档站与可参考的企业落地案例

## 参与贡献

欢迎提交 Issue 和 PR，尤其欢迎来自真实企业场景的需求与踩坑记录。

- 提交前请阅读 [CONTRIBUTING.md](CONTRIBUTING.md)
- 讨论设计请到 [Discussions](https://github.com/geniulo/Kraft/discussions)
- 提交缺陷请使用 Issue 模板，并尽量附上最小复现

## 许可证

[Apache License 2.0](LICENSE) © Geniulo
