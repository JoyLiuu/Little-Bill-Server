# 记账本后端服务 (wx-accounting-server)

这是一个基于 Spring Boot 开发的记账本后端服务，为微信小程序/前端提供 RESTful API 接口。

## 技术栈

- **框架**: Spring Boot 3.2.0
- **JDK**: Java 17
- **数据库**: MySQL 8.0
- **ORM**: MyBatis Plus 3.5.5
- **构建工具**: Maven

## 项目结构

```
wx-accounting-server/
├── src/main/java/com/wxaccounting/
│   ├── WxAccountingApplication.java    # 启动类
│   ├── common/                          # 通用类
│   │   ├── Result.java                  # 统一返回结果
│   │   └── PageResult.java              # 分页结果
│   ├── config/                          # 配置类
│   │   ├── CorsConfig.java              # 跨域配置
│   │   └── MybatisPlusConfig.java       # MyBatis Plus配置
│   ├── controller/                      # 控制器层
│   │   ├── UserController.java
│   │   ├── RecordController.java
│   │   ├── FundPoolController.java
│   │   ├── BudgetController.java
│   │   └── AnnualReportController.java
│   ├── dto/                             # 数据传输对象
│   │   ├── CategoryStatDTO.java
│   │   ├── DailyStatDTO.java
│   │   ├── MonthlyStatDTO.java
│   │   ├── StatisticsDTO.java
│   │   └── AnnualReportDTO.java
│   ├── entity/                          # 实体类
│   │   ├── User.java
│   │   ├── Record.java
│   │   ├── FundPool.java
│   │   ├── FundOperation.java
│   │   └── Budget.java
│   ├── mapper/                          # 数据访问层
│   │   ├── UserMapper.java
│   │   ├── RecordMapper.java
│   │   ├── FundPoolMapper.java
│   │   ├── FundOperationMapper.java
│   │   └── BudgetMapper.java
│   └── service/                         # 业务逻辑层
       ├── UserService.java
       ├── RecordService.java
       ├── FundPoolService.java
       ├── FundOperationService.java
       ├── BudgetService.java
       └── impl/                          # 实现类
           ├── UserServiceImpl.java
           ├── RecordServiceImpl.java
           ├── FundPoolServiceImpl.java
           ├── FundOperationServiceImpl.java
           └── BudgetServiceImpl.java
├── src/main/resources/
│   ├── application.yml                  # 应用配置
│   └── db/
│       └── init.sql                     # 数据库初始化脚本
└── pom.xml                              # Maven配置
```

## 核心功能模块

### 1. 用户管理
- 用户登录/注册
- 用户信息获取与更新

### 2. 记账管理
- 记账记录的增删改查
- 今日/当月/指定日期/指定月份的记录查询
- 分类统计、每日统计、每月统计

### 3. 资金池管理
- 资金池的增删改查
- 资金存入/取出
- 操作记录查询

### 4. 预算管理
- 月度预算设置
- 预算查询

### 5. 统计报表
- 综合统计数据
- 年度报告

## 数据库表结构

| 表名 | 说明 |
|------|------|
| `user` | 用户表 |
| `record` | 记账记录表 |
| `fund_pool` | 资金池表 |
| `fund_operation` | 资金池操作记录表 |
| `budget` | 预算表 |

## 快速开始

### 1. 环境准备
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 2. 数据库初始化
```bash
mysql -u root -p < src/main/resources/db/init.sql
```

### 3. 配置修改
修改 `src/main/resources/application.yml` 中的数据库连接信息：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/wx_accounting?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
```

### 4. 编译运行
```bash
# 编译
mvn clean package

# 运行
java -jar target/wx-accounting-server-1.0.0.jar

# 或直接使用Maven运行
mvn spring-boot:run
```

服务启动后，访问 `http://localhost:8080` 即可。

## API 接口文档

主要 API 接口路径：

| 路径 | 说明 |
|------|------|
| `/api/user/**` | 用户相关接口 |
| `/api/record/**` | 记账记录接口 |
| `/api/fund/**` | 资金池接口 |
| `/api/budget/**` | 预算接口 |
| `/api/annual-report/**` | 年度报告接口 |

## 前端对接

本后端服务与记账本前端项目配合使用，前端项目地址：`/Users/lufei/Documents/trae_projects/wx-accounting`

前端技术栈：
- Vue 3 + TypeScript
- UniApp（微信小程序 + H5）
- Pinia 状态管理

## 许可证

MIT License
