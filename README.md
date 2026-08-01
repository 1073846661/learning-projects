# 学习项目合集

个人编程学习过程中的练习项目汇总，涵盖 Java、MySQL、Python 三个方向。

## 项目结构

| 目录 | 内容 | 技术栈 |
|------|------|--------|
| `student-management/` | 学生管理系统（增删改查） | Java、面向对象 |
| `jdbc-demo/` | JDBC 数据库连接练习 | Java、JDBC、MySQL |
| `mybatis-plus-demo/` | Spring Boot + MyBatis-Plus 项目 | Spring Boot 3、MyBatis-Plus |
| `mysql-practice/` | MySQL 指令练习汇总 | SQL |
| `python-practice/` | Python 每日练习 | Python |

## 各项目说明

### student-management - 学生管理系统

用 Java 实现的命令行学生管理系统，支持增、删、改、查、按专业统计人数等功能。

- 采用面向对象设计，使用操作类（Operation）模式解耦各功能
- 包含自定义异常处理（StudentOperationException）
- 各操作类：AddOperation、DeleteOperation、UpdateOperation、FindAllOperation、FindByIdOperation、FindByNameOperation、CountByMajorOperation

### jdbc-demo - JDBC 练习

Java JDBC 基础练习，包括：

- JdbcDemo.java - 基础数据库连接与查询
- LoginWithStatement.java - 使用 Statement 实现登录（演示 SQL 注入风险）
- LoginWithPreparedStatement.java - 使用 PreparedStatement 实现登录（防注入）

> 依赖：mysql-connector-j-8.4.0.jar（位于 lib/ 目录）

### mybatis-plus-demo - Spring Boot + MyBatis-Plus

基于 Spring Boot 3 和 MyBatis-Plus 的示例项目：

- 分层架构：Entity -> Mapper -> Service -> Controller
- 配置了分页插件（MybatisPlusConfig）
- 对 student 表实现 CRUD 操作

### mysql-practice - MySQL 练习汇总

MySQL 指令练习汇总，按主题分类：

DDL -> 约束 -> DML -> DQL 基础 -> DQL 条件 -> 分页 -> 聚合分组 -> JOIN -> 子查询 -> 索引 -> 事务

> 使用方式：在 DBeaver 中 Alt+X 全量执行，或 Ctrl+Enter 逐条执行

### python-practice - Python 每日练习

| 文件 | 练习内容 |
|------|----------|
| day1_practice.py | FizzBuzz、列表去重、字典操作（成绩统计、购物车） |
| day2_practice.py | 函数（默认参数、关键字参数、*args 不定参数） |
| day3_practice.py | 面向对象（类的定义、封装、私有属性） |
| day4_practice.py | 文件操作（日志文件分析器、异常处理） |

## 开发环境

- JDK 17
- MySQL 8.0
- Python 3.x
- Maven 3.9.x
