# Sheng-ticket

Sheng-ticket 是面向企业工单审批场景的模块化单体项目。

## 技术栈

- JDK 17
- Spring Boot 3.3
- Spring Security（阶段 2 接入）
- MyBatis-Plus 3.5
- MySQL 8
- Redis
- Vue 3（前端后续接入）

## 目录说明

```text
src/main/java/cn/com/laning/ticket
├── auth            登录、令牌和鉴权
├── organization    用户、部门和角色
├── ticket          工单主体、评论和分派
├── workflow        工单状态机和流转规则
├── audit           操作审计和工单历史
├── notification    站内通知和异步通知
├── common          统一响应和分页对象
├── config          全局配置
├── controller      HTTP 接口
├── exception       业务异常和全局异常处理
├── mapper          MyBatis-Plus Mapper
├── model           实体、DTO、VO、枚举
└── service         业务服务接口与实现
```

## 本地启动

当前机器已经安装了 JDK 17，路径为 `E:\develep\jdk`。在 PowerShell 中执行：

```powershell
$env:JAVA_HOME = 'E:\develep\jdk'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

java -version
mvn test
mvn spring-boot:run
```

启动成功后访问：

```text
GET http://localhost:8124/api/health
```

预期响应：

```json
{
  "code": 0,
  "data": {
    "status": "UP"
  },
  "message": "ok"
}
```

## MySQL

创建数据库：

```powershell
mysql -u root -p -e "source E:/java-code/Sheng-ticket/sql/00_create_database.sql"
```

然后复制本地配置模板：

```powershell
Copy-Item .\src\main\resources\application-local.yaml.example `
  .\src\main\resources\application-local.yaml
```

在 `application-local.yaml` 中填写本机数据库密码。该文件已被 `.gitignore` 排除，不会提交。

数据库连接也可以通过 `DB_URL`、`DB_USERNAME`、`DB_PASSWORD` 环境变量覆盖。

## 当前基础设施

- 统一响应：`BaseResponse`、`ResultUtils`
- 异常体系：`BusinessException`、`ErrorCode`、`ThrowUtils`
- 全局异常处理：参数校验、JSON 格式、业务异常、未知异常
- MyBatis-Plus：Mapper 扫描、MySQL 分页插件、逻辑删除、下划线字段映射
- Jackson：Long 序列化为字符串，避免前端精度丢失
- CORS：开发阶段跨域配置
