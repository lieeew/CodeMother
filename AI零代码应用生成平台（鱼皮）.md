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

## 门面模式（就好像一个酒店前台）

他那里汇总了很多业务。



## 几种代码的开发模式：

1. 策略模式：对HTML解析策略和多文件解析策略分别对同一接口进行不同的实现。
2. 模板方法模式：在抽象父类中定义操作的标准流程，将一些具体实现步骤交给子类，使得子类可以在不改变流程的情况下重新定义某些特定步骤。
3. 执行器模式：在使用工厂模式的背景下，由于每种生成模式的参数和返回值不同，很难通过对工厂模式创建出来的对象进行统一的调用。对于方法参数不同的策略模式和模板方法模式，建议使用执行器模式来进一步进行调用。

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

