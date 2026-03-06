# AI零代码应用生成平台（鱼皮）

## 了解“泛型函数”的各个泛型声明的含义

```java
public static <T> BaseResponse<T>success(T data){
    return new BaseResponse<>(0,data,"ok");
}
```

>其中的第一个<T>为当前方法声明泛型T

## AI的promt编写指南

参考网址：[Prompt编写原则高级优化技巧-大模型服务平台百炼-阿里云](https://help.aliyun.com/zh/model-studio/prompt-engineering-guide)

1. **技巧一**：为模型提供输出样例
2. **技巧二**：设定完成任务的步骤
3. **技巧三**：使用分隔符号区分单元
4. **技巧四**：引导模型“思考”

在获取到 promt 时，可以先利用一些大模型进行测试。

## LangChain4j（与spring AI同为AI开发框架）

官方网址：[Introduction | LangChain4j](https://docs.langchain4j.dev/intro/)

鱼皮教程：[LangChain4j 实战教程 | AI 编程助手项目 - 编程导航 - 程序员编程学习交流社区](https://www.codefather.cn/course/1943267371799080961)

## Git使用技巧

可以在.gitignore中添加本地配置文件application-local.yml。

1. 一方面可以配置出一个本地环境
2. 另一方面可以避免上传到github等开源代码平台时泄露自己的AI的API key。

## Spring 开发技巧

​	Spring Boot支持多环境配置，通常会有不同的配置文件对应不同环境，如：

1. application.yml（默认配置）
2. application-local.yml（本地开发环境）
3. application-dev.yml（开发环境）
4. application-test.yml（测试环境）
5. application-prod.yml（生产环境）

​	在主配置文件下输入如下的配置信息，就可以它会优先使用local环境特定的配置，例如数据库连接、端口号、日志级别等，这使得开发者可以在不同环境中使用不同的配置而无需修改代码。

`激活local环境：spring: active: local `

## 使用Spring boot在测试时使用@SpringBootTest

作用：

1. 启动Spring Boot应用上下文：它会在测试期间启动完整的Spring Boot应用上下文，加载所有的Bean，包括配置类、服务类、控制器等，使你能够在接近真实运行环境的情况下进行测试。
2. 集成测试：与单元测试不同，@SpringBootTest 支持集成测试，可以测试多个组件之间的协作，比如测试服务类与数据库、外部API或其他服务的交互。
3. 自动配置：继承了Spring Boot的自动配置特性，会根据classpath中的依赖自动配置相应的Bean，这样测试时不需要手动配置大量的Bean。
4. 依赖注入：允许在测试类中使用 @Resource 或 @Autowired 注解注入需要测试的Bean，如代码中注入了 aiCodeGeneratorService。
5. 测试真实场景：可以在测试中访问真实的配置属性、数据库连接和其他外部资源（除非特别配置为模拟），从而更准确地测试应用程序的行为。

## 介绍一些开发时常用的模式

##### 1、策略模式

将每个算法封装起来，并让它们可以相互替换，使得算法的变化不会影响算法的代码，让项目更好维护和扩展。

```mermaid
flowchart TD
    A[客户端<br/>Client] --> B[策略接口<br/>CodeParser&lt;T&gt;]
    B --> C[HTML解析策略<br/>HtmlCodeParser]
    B --> D[多文件解析策略<br/>MultiFileCodeParser]
    C --> E[返回HtmlCodeResult]
    D --> F[返回MultiFileCodeResult]
    
    style A fill:#e3f2fd,stroke:#1976d2,stroke-width:2px
    style B fill:#e8f5e9,stroke:#388e3c,stroke-width:2px
    style C fill:#f3e5f5,stroke:#7b1fa2,stroke-width:2px
    style D fill:#f3e5f5,stroke:#7b1fa2,stroke-width:2px
    style E fill:#fce4ec,stroke:#c2185b,stroke-width:2px
    style F fill:#fce4ec,stroke:#c2185b,stroke-width:2px
```

这是一个典型的**策略模式**实现：

1. **开闭原则**：新增解析策略时无需修改现有代码
2. **依赖倒置**：客户端依赖抽象接口，而非具体实现
3. **单一职责**：每种解析策略只负责一种解析逻辑



##### 2、模板方法模式

在抽象父类中定义了操作的标准流程，将一些具体的实现步骤交给子类，使得子类可以在不改变流程的情况下重新定义某些特定步骤。

```mermaid
flowchart TD
    A[抽象模板类<br/>CodeFileSaverTemplate&lt;T&gt;] --> B[模板方法<br/>saveCode&#40;&#41;]
    A --> C[HTML保存器<br/>HtmlCodeFileSaverTemplate]
    A --> D[多文件保存器<br/>MultiFileCodeFileSaverTemplate]
    
    B --> E[saveFiles&#40;&#41; - 抽象方法]
    C --> F[实现saveFiles&#40;&#41;<br/>保存index.html]
    D --> G[实现saveFiles&#40;&#41;<br/>保存html+css+js]
    
    style A fill:#fff3e0,stroke:#f57c00,stroke-width:2px
    style B fill:#e8f5e9,stroke:#388e3c,stroke-width:2px
    style C fill:#e3f2fd,stroke:#1976d2,stroke-width:2px
    style D fill:#e3f2fd,stroke:#1976d2,stroke-width:2px
    style E fill:#f3e5f5,stroke:#7b1fa2,stroke-width:2px
    style F fill:#fce4ec,stroke:#c2185b,stroke-width:2px
    style G fill:#fce4ec,stroke:#c2185b,stroke-width:2px
```





## 为什么实体类喜欢实现Serializable 接口？且相应的下面存在一个名为serialVersionUID的变量？

```java
@Data
public class AppAddRequest implements Serializable {
    /**
     * 应用初始化的 prompt
     */
    private String initPrompt;

    private static final long serialVersionUID = 1L;
}

```

第一个问题：使相应的对象能够被转换为字节流进行传输或存储。

第二个问题：serialVersionUID 是一个 long 类型的静态常量，用于标识类的序列化版本。

## 怎么快捷建立测试端口？

用户功能的开发的关键

用户登陆功能的开发：

1、数据模型

```java
@Data
public class UserLoginRequest implements Serializable {
    private static final long serialVersionUID = 3191241716373120793L;
    /**
     * 账号
     */
    private String userAccount;
    /**
     * 密码
     */
    private String userPassword;
}

```

2、数据脱敏

当将用户信息返回给前端的时候一定要进行数据脱敏，对此要给用户创建一个相应的vo类。

```java
@Data
public class LoginUserVO implements Serializable {

    /**
     * 用户 id
     */
    private Long id;

    /**
     * 账号
     */
    private String userAccount;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 用户头像
     */
    private String userAvatar;

    /**
     * 用户简介
     */
    private String userProfile;

    /**
     * 用户角色：user/admin
     */
    private String userRole;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    private static final long serialVersionUID = 1L;
}

```



## MySQL相关的笔记：

1、在建表语句中的"primary key"是什么意思？

```mysql
CREATE TABLE 表名 (
    id    bigint auto_increment comment 'id' primary key,
    其他字段...
);
```

- **`primary key`**：设置为主键，唯一标识每一条记录

## 用户模块相关笔记：



## 如何将生成的网页文件部署到WEB服务器上







## 在启动项目的时候遇到循环依赖的情况

```
***************************
APPLICATION FAILED TO START
***************************

Description:

The dependencies of some of the beans in the application context form a cycle:

   appController (field private org.example.yingaicodemother.service.AppService org.example.yingaicodemother.controller.AppController.appService)
┌─────┐
|  appServiceImpl
↑     ↓
|  chatHistoryServiceImpl
└─────┘


Action:

Relying upon circular references is discouraged and they are prohibited by default. Update your application to remove the dependency cycle between beans. As a last resort, it may be possible to break the cycle automatically by setting spring.main.allow-circular-references to true.


Process finished with exit code 1
```

### 解决方法

可以使用@Lazy 注解解决。比如在 ChatHistoryServiceImpl引入AppService 时添加注解：

```
@Resource
@Lazy
private AppService appService;
```

## Redis和caffine的区别？

Caffeine和Redis在Java开发中都是常用的缓存技术，但它们的定位和使用场景有本质区别。简单来说，**Caffeine是一个运行在应用内部的本地缓存，而Redis是一个独立于应用运行的分布式缓存中间件**。

### 🚀 实际应用：如何选择与结合？

在实际项目中，它们并不是非此即彼的竞争关系，而常常是**协同工作的伙伴**。

一个经典的**多级缓存**架构是这样的：

1. **一级缓存 (L1)**：使用 **Caffeine**。当请求到来，应用会**最优先**查询Caffeine。如果能找到数据，就直接返回，这个过程速度最快，没有网络开销。
2. **二级缓存 (L2)**：使用 **Redis**。如果Caffeine中没有数据（缓存未命中），再去查询Redis。因为Redis是共享的，所以能找到其他应用节点或之前缓存的数据。
3. **最终数据源**：如果Redis中也没有，最后才去查询数据库，并将查询结果回填到Redis和Caffeine中，以便下次快速访问。

这个组合拳的好处是：**既能利用Caffeine的极致速度挡住绝大部分请求，又能利用Redis的共享能力保证数据在集群层面的一致性和容量的可扩展性**，同时极大地降低了对后端数据库的压力。
