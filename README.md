# Kraftvarsel

> *En AI-agent for kunnskapsspørsmål om kraftforsyning og væravhengig kraftproduksjon.*
>
> 面向电力供应与天气依赖型发电知识问答的 AI 智能体。

**Kraftvarsel**（挪威语：「电力预报」，与 `værvarsel` 天气预报同构）是 **Lykketreff** 旗下的电力领域智能体项目。项目以 Spring Boot 4.x 与 Spring AI 2.x 为技术底座，从电力知识问答出发，逐步构建面向**发电能力预测、天气预测、能源消耗预测与电力能源交易**的辅助决策能力，希望让专业知识与数据预测更可靠、更易获取，为电力行业的高效运行与低碳转型贡献力量。

---

## 项目愿景

电力系统正变得越来越复杂：高比例可再生能源让发电侧与天气深度耦合，电力市场的实时性与波动性不断提升，行业知识、运行数据与交易决策之间的鸿沟也日益明显。

Kraftvarsel 希望以智能体（AI Agent）为纽带，把**领域知识、气象与电力数据、分析工具**连接起来，服务于：

- **行业从业者**——快速检索标准、规程、市场规则与设备机理，降低信息检索成本；
- **分析与调度人员**——结合天气条件辅助研判发电能力、负荷走势与供需形势；
- **市场参与者**——在透明、可追溯的前提下获得交易分析与风险提示；
- **研究者与开发者**——提供可扩展的电力领域 Agent 参考实现。

> **定位声明**：本项目致力于提供知识问答与预测辅助能力，所有输出均应结合专业判断核验；涉及交易与决策的内容仅作信息参考，不构成投资、交易或调度指令。

---

## 核心能力

| 方向           | 目标                                   | 典型问题                                       | 状态   |
| ------------ | ------------------------------------ | ------------------------------------------ | ---- |
| **电力知识问答**   | 基于 RAG 的领域知识库，回答术语、规程、市场机制、设备与运行机理问题 | 「什么是 `væravhengig produksjon`？」「现货价格如何形成？」 | 规划中  |
| **天气与气象解读**  | 接入气象预报，把温度、降水、风速、融雪等转化为电力视角的影响分析     | 「未来一周降水偏少对水电来水意味着什么？」                      | 规划中  |
| **发电能力预测**   | 面向水电、风电、光伏等天气依赖型电源，辅助研判可用出力与发电量      | 「下周大风时段风电出力区间如何？」                          | 规划中  |
| **能源消耗预测**   | 结合气温、季节与历史负荷，辅助短中期用电需求预测             | 「寒潮来袭时区域负荷峰值可能出现在何时？」                      | 规划中  |
| **电力能源交易辅助** | 汇总供需、价格与气象信号，提供市场态势摘要与风险提示           | 「本周电价波动的主要驱动因素有哪些？」                        | 远期规划 |

所有预测类能力都将遵循**可解释、可溯源、标注不确定性**的原则，明确区分「事实数据」「模型推断」与「推测性结论」。

---

## 技术栈

| 层次    | 选型                                | 说明                                                     |
| ----- | --------------------------------- | ------------------------------------------------------ |
| 应用框架  | **Spring Boot 4.x**               | 基于 Spring Framework 7 与 Jakarta EE 11，模块化、原生可观测性       |
| AI 编排 | **Spring AI 2.x**                 | `ChatClient`、Tool Calling、RAG、Chat Memory、MCP 等能力      |
| 运行环境  | **Java 21+**（推荐 Java 25）          | Spring Boot 4 最低基线为 Java 17，Spring AI 2.x 开发要求 Java 21 |
| 构建工具  | Maven 3.6.3+ / Gradle 8.14+ 或 9.x | 通过 `spring-ai-bom` 统一管理依赖版本                            |
| 知识与检索 | 向量存储 + RAG Advisor                | 支持按部署环境替换向量库与 Embedding 模型                             |
| 可观测性  | OpenTelemetry / Micrometer        | 记录模型调用、工具执行与检索链路                                       |

模型与数据源通过可插拔接口接入，不绑定单一模型供应商或特定电力市场数据源。

---

## 架构概览

```mermaid
flowchart LR
    subgraph Sources["数据与知识来源"]
        KB["电力文档 / 标准 / 市场规则"]
        Weather["气象预报与观测"]
        Power["发电、负荷与价格数据"]
    end

    subgraph Platform["Kraftvarsel · Spring Boot 4.x + Spring AI 2.x"]
        Ingest["知识入库与索引"]
        Vector["向量存储 / RAG"]
        Agent["Agent 编排 · ChatClient"]
        Memory["对话记忆"]
        Tools["领域工具 · Tool Calling"]
    end

    subgraph Outputs["应用场景"]
        QA["知识问答"]
        Forecast["发电 / 天气 / 负荷预测"]
        Market["交易辅助分析"]
    end

    KB --> Ingest --> Vector --> Agent
    Weather --> Tools
    Power --> Tools
    Tools --> Agent
    Memory --> Agent
    Agent --> QA
    Agent --> Forecast
    Agent --> Market
```

---

## 快速开始

### 前置条件

- JDK 21 或更高版本（推荐 Java 25）
- Maven 3.6.3+ 或 Gradle 8.14+ / 9.x
- 所用模型供应商的 API Key（通过环境变量提供，**不写入代码库**）

### 依赖管理

Spring AI 2.x 与 Spring Boot 4.0.x / 4.1.x 配套使用，通过 BOM 引入（版本以 Maven Central 最新 2.0.x 为准）：

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.ai</groupId>
            <artifactId>spring-ai-bom</artifactId>
            <version>2.0.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <!-- 示例：按需替换为其他供应商，如 spring-ai-starter-model-anthropic -->
    <dependency>
        <groupId>org.springframework.ai</groupId>
        <artifactId>spring-ai-starter-model-openai</artifactId>
    </dependency>
</dependencies>
```

### 配置示例

```yaml
spring:
  ai:
    openai:
      api-key: ${OPENAI_API_KEY}
```

```bash
export OPENAI_API_KEY="your-api-key"
./mvnw spring-boot:run
```

> 项目当前处于设计与搭建阶段，以上为技术栈与依赖约定示例；可用模块与启动方式将随首个版本发布更新。

---

## 路线图

1. **阶段一 · 知识底座**：搭建 Spring Boot 4.x + Spring AI 2.x 工程骨架，实现电力领域文档入库、RAG 问答与术语表。
2. **阶段二 · 数据与工具**：接入气象与电力数据接口，沉淀可复用的领域 Tool Calling 能力，补齐引用溯源与不确定性标注。
3. **阶段三 · 预测辅助**：实现天气影响解读、发电能力预测与能源消耗预测的辅助分析流程。
4. **阶段四 · 交易辅助**：构建市场态势摘要、情景对比与风险提示能力，持续完善评估与回测机制。

---

## 设计原则

- **来源可追溯**：知识类回答给出引用出处；预测类输出标注数据来源、时间范围与假设条件。
- **不确定性显式化**：区分确定事实与模型推断，不给出缺乏依据的确定性结论。
- **安全边界**：API Key 与敏感凭据仅来自环境变量；工具调用在服务端完成鉴权；交易相关功能仅作辅助参考。
- **可插拔与可替换**：模型、向量库、气象与电力数据源均通过接口抽象，便于按地区与场景适配。

---

## 挪威语术语对照

项目名称与核心概念取自挪威语，能力设计面向全球电力场景：

| 挪威语                      | 中文          | 备注                                       |
| ------------------------ | ----------- | ---------------------------------------- |
| `Lykketreff`             | 幸运的巧合、恰好的相遇 | 账号 / 组织名                                 |
| `Kraftvarsel`            | 电力预报        | 项目名，与 `værvarsel` 同构                     |
| `kraft`                  | 电力、电能       | 行业用语（`kraftforsyning` 供电、`kraftpris` 电价） |
| `strøm`                  | 电流、用电       | 日常用语（`strømpris`、`strømforbruk`）         |
| `elektrisitet`           | 电（正式/学科用语）  | `elektrisitetsforsyning`                 |
| `værvarsel`              | 天气预报        | 气象预测基础                                   |
| `væravhengig produksjon` | 天气依赖型发电     | 水电、风电、光伏等                                |
| `kraftsituasjonen`       | 电力供需形势      | 亦为 NVE 周报名称                              |
| `kunnskapsspørsmål`      | 知识问答        | 项目起点                                     |

---

## 参与贡献

欢迎电力行业从业者、气象与数据领域研究者以及 Spring AI 开发者提出 Issue、补充领域知识或参与工具与数据源适配。提交前请说明数据来源与适用边界，避免将未经核实的行业规则写入知识库。

## 许可证

待定（将在首个公开版本发布时明确）。

---

*Kraftvarsel · Built with Spring Boot 4.x and Spring AI 2.x · A project by Lykketreff*
