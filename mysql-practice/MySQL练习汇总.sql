-- ================================================================
--  MySQL 指令练习汇总（7月2日 - 7月11日）
--  分类：DDL → 约束 → DML → DQL基础 → DQL条件 → 分页 → 聚合分组 → JOIN → 子查询 → 索引 → 事务
--  使用方式：在 DBeaver 中 Alt+X 全量执行，或 Ctrl+Enter 逐条执行
-- ================================================================


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  01. DDL — 数据定义语言                                       ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ---------- 1.1 创建数据库 ----------
CREATE DATABASE IF NOT EXISTS study;
CREATE DATABASE IF NOT EXISTS study2;

-- ---------- 1.2 选择数据库 ----------
USE study;
-- USE study2;  -- 需要时切换


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  02. 建表 — study 库（简单版 → 带约束版 → user/account）      ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ---------- 2.1 student 表（简单版） ----------
DROP TABLE IF EXISTS student;

CREATE TABLE IF NOT EXISTS student (
    id     INT PRIMARY KEY AUTO_INCREMENT,
    name   VARCHAR(20),
    age    INT,
    gender VARCHAR(5)
);

-- ---------- 2.2 student 表（带约束版，DROP 后重建） ----------
DROP TABLE IF EXISTS student;

CREATE TABLE student (
    id     INT PRIMARY KEY AUTO_INCREMENT,
    name   VARCHAR(20)  NOT NULL,
    phone  VARCHAR(11)  UNIQUE,
    age    INT          DEFAULT 18,
    gender VARCHAR(5)
);

-- ---------- 2.3 user 表 ----------
CREATE TABLE user (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(20) NOT NULL,
    email    VARCHAR(50) UNIQUE,
    status   INT DEFAULT 1
);

-- ---------- 2.4 account 表 ----------
CREATE TABLE account (
    id     INT PRIMARY KEY AUTO_INCREMENT,
    name   VARCHAR(20),
    blance INT
);


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  03. 建表 — study2 库（student + score 外键关联）            ║
-- ╚══════════════════════════════════════════════════════════════╝

USE study2;

-- 删除顺序：先子表（有外键）后父表
DROP TABLE IF EXISTS score;
DROP TABLE IF EXISTS student;

CREATE TABLE IF NOT EXISTS student (
    id     INT PRIMARY KEY AUTO_INCREMENT,
    name   VARCHAR(50) NOT NULL,
    phone  VARCHAR(20) UNIQUE,
    age    INT DEFAULT 18,
    gender VARCHAR(2)
);

CREATE TABLE IF NOT EXISTS score (
    id         INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    `subject`  VARCHAR(50),                                          -- subject 是保留字，必须用反引号
    score      INT,
    exam_date  DATE,
    CONSTRAINT score_student FOREIGN KEY (student_id) REFERENCES student(id)
);


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  04. DML — 数据操作（INSERT / UPDATE / DELETE）               ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ======================== study 库数据 ========================
USE study;

-- ---------- 4.1 INSERT — 三种写法 ----------

-- 写法1：指定列插入（推荐）
INSERT INTO student(name, age, gender) VALUES('张三', 20, '男');
INSERT INTO student(name, age, gender) VALUES('李四', 21, '女');
INSERT INTO student(name, age, gender) VALUES('王五', 22, '男');
INSERT INTO student(name, age, gender) VALUES('赵六', 19, '女');
INSERT INTO student(name, age, gender) VALUES('张伟', 23, '男');

-- 写法2：全列插入（id 填 NULL 让它自增）
INSERT INTO student VALUES(NULL, '刘芳', 20, '女');
INSERT INTO student VALUES(NULL, '陈明', 24, '男');
INSERT INTO student VALUES(NULL, '杨静', 18, '女');
INSERT INTO student VALUES(NULL, '张磊', 21, '男');
INSERT INTO student VALUES(NULL, '孙丽', 22, '女');

-- 写法3：批量插入（推荐，高效）
INSERT INTO student(name, age, gender)
VALUES('张三', 20, '男'), ('李四', 21, '女'), ('王五', 22, '男'),
      ('赵六', 19, '女'), ('张伟', 23, '男'), ('刘芳', 20, '女'),
      ('陈明', 24, '男'), ('杨静', 18, '女'), ('张磊', 21, '男'),
      ('孙丽', 22, '女');

-- 带约束版 student 的批量插入（20条）
INSERT INTO student(name, phone, age, gender)
VALUES('学生01','13800000001',20,'男'), ('学生02','13800000002',21,'女'),
      ('学生03','13800000003',22,'男'), ('学生04','13800000004',19,'女'),
      ('学生05','13800000005',23,'男'), ('学生06','13800000006',20,'女'),
      ('学生07','13800000007',21,'男'), ('学生08','13800000008',22,'女'),
      ('学生09','13800000009',18,'男'), ('学生10','13800000010',19,'女'),
      ('学生11','13800000011',24,'男'), ('学生12','13800000012',20,'女'),
      ('学生13','13800000013',21,'男'), ('学生14','13800000014',22,'女'),
      ('学生15','13800000015',23,'男'), ('学生16','13800000016',18,'女'),
      ('学生17','13800000017',25,'男'), ('学生18','13800000018',20,'女'),
      ('学生19','13800000019',21,'男'), ('学生20','13800000020',22,'女');

-- account 表数据
INSERT INTO account(name, blance) VALUES('A', 1000), ('B', 1000);

-- ---------- 4.2 UPDATE — 修改数据（必须带 WHERE！） ----------
UPDATE student SET age = 25 WHERE name = '张三';

-- ---------- 4.3 DELETE — 删除数据（必须带 WHERE！） ----------
DELETE FROM student WHERE name = '张三';

-- 删除全表数据（慎用！id 不重置，下次从 11 开始）
-- DELETE FROM student;


-- ======================== study2 库数据 ========================
USE study2;

-- student 表数据（15条 + 1条测试无成绩）
INSERT INTO student(name, phone, age, gender)
VALUES('张三','13800000001',20,'男'), ('李四','13800000002',21,'女'),
      ('张伟','13800000003',22,'男'), ('王芳','13800000004',19,'女'),
      ('张磊','13800000005',23,'男'), ('刘静','13800000006',20,'女'),
      ('陈明','13800000007',24,'男'), ('杨丽','13800000008',18,'女'),
      ('赵强','13800000009',21,'男'), ('孙敏','13800000010',22,'女'),
      ('周涛','13800000011',25,'男'), ('吴婷','13800000012',19,'女'),
      ('郑爽','13800000013',20,'男'), ('马琳','13800000014',23,'女'),
      ('张杰','13800000015',21,'男');

INSERT INTO student(name, phone, age, gender)
VALUES('测试无成绩','13900000000', 30, '男');

-- score 表数据（30条）
INSERT INTO score(student_id, `subject`, score, exam_date)
VALUES(1,'语文',85,'2026-06-15'), (1,'数学',92,'2026-06-16'),
      (2,'语文',78,'2026-06-15'), (2,'数学',88,'2026-06-16'),
      (3,'语文',90,'2026-06-15'), (3,'数学',95,'2026-06-16'),
      (4,'语文',72,'2026-06-15'), (4,'数学',80,'2026-06-16'),
      (5,'语文',88,'2026-06-15'), (5,'数学',76,'2026-06-16'),
      (6,'语文',65,'2026-06-15'), (6,'数学',70,'2026-06-16'),
      (7,'语文',93,'2026-06-15'), (7,'数学',89,'2026-06-16'),
      (8,'语文',81,'2026-06-15'), (8,'数学',77,'2026-06-16'),
      (9,'语文',74,'2026-06-15'), (9,'数学',85,'2026-06-16'),
      (10,'语文',86,'2026-06-15'), (10,'数学',91,'2026-06-16'),
      (11,'语文',68,'2026-06-15'), (11,'数学',73,'2026-06-16'),
      (12,'语文',82,'2026-06-15'), (12,'数学',87,'2026-06-16'),
      (13,'语文',79,'2026-06-15'), (13,'数学',84,'2026-06-16'),
      (14,'语文',71,'2026-06-15'), (14,'数学',66,'2026-06-16'),
      (15,'语文',89,'2026-06-15'), (15,'数学',94,'2026-06-16');


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  05. DQL — 基础查询                                           ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ---------- 5.1 查询全部 ----------
SELECT * FROM student;

-- ---------- 5.2 统计行数 ----------
SELECT COUNT(*) FROM student;
SELECT COUNT(*) FROM score;


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  06. DQL — 条件查询（WHERE）                                  ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ---------- 6.1 等值查询 ----------
SELECT * FROM student WHERE name = '张三';

-- ---------- 6.2 BETWEEN 范围查询（包含边界） ----------
SELECT * FROM student WHERE age BETWEEN 20 AND 22;
SELECT * FROM student WHERE age BETWEEN 18 AND 20;

-- ---------- 6.3 LIKE 模糊查询 ----------
SELECT * FROM student WHERE name LIKE '张%';      -- 以"张"开头（走索引）
SELECT * FROM student WHERE name LIKE '%张%';     -- 包含"张"（索引失效）

-- ---------- 6.4 IN 集合查询 ----------
SELECT * FROM student WHERE gender IN ('女');

-- ---------- 6.5 多条件组合 ----------
SELECT * FROM student
WHERE age BETWEEN 19 AND 23 AND gender = '女'
ORDER BY age ASC;


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  07. DQL — 排序（ORDER BY）                                   ║
-- ╚══════════════════════════════════════════════════════════════╝

SELECT * FROM student ORDER BY age DESC;                          -- 降序
SELECT * FROM student WHERE name LIKE '张%' ORDER BY age DESC;    -- 条件 + 排序


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  08. DQL — 分页查询（LIMIT）                                  ║
-- ║  公式：起始索引 = (当前页 - 1) × 每页条数                     ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ---------- 8.1 基本分页（每页5条） ----------
SELECT * FROM student LIMIT 0, 5;     -- 第1页
SELECT * FROM student LIMIT 5, 5;     -- 第2页
SELECT * FROM student LIMIT 10, 5;    -- 第3页

-- ---------- 8.2 排序后分页 ----------
SELECT * FROM student ORDER BY age DESC LIMIT 3, 3;   -- 年龄降序第4~6名

-- ---------- 8.3 条件 + 排序 + 分页（三件套） ----------
SELECT * FROM student
WHERE age > 20 AND gender = '女'
ORDER BY age ASC
LIMIT 0, 2;


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  09. 聚合函数与分组查询                                       ║
-- ║  五大函数：COUNT / SUM / AVG / MAX / MIN                      ║
-- ║  WHERE 过滤行（分组前）  HAVING 过滤分组（分组后）            ║
-- ╚══════════════════════════════════════════════════════════════╝

USE study2;

-- ---------- 9.1 五大聚合函数 ----------
SELECT COUNT(*) FROM student;
SELECT AVG(score)  FROM score WHERE `subject` = '数学';
SELECT SUM(score)  FROM score WHERE `subject` = '语文';
SELECT MAX(score), MIN(score) FROM score;

-- ---------- 9.2 GROUP BY 分组统计 ----------
SELECT AVG(score) FROM score GROUP BY `subject`;        -- 每科平均分
SELECT SUM(score) FROM score GROUP BY student_id;       -- 每个学生总分

-- ---------- 9.3 WHERE + GROUP BY + HAVING + ORDER BY（综合） ----------

-- 每科平均分 > 75，降序排列
SELECT `subject`, AVG(score)
FROM score GROUP BY `subject`
HAVING AVG(score) > 75
ORDER BY AVG(score) DESC;

-- 6月16日考试中总分 > 160 的学生
SELECT student_id, SUM(score)
FROM score
WHERE exam_date = '2026-06-16'
GROUP BY student_id
HAVING SUM(score) > 160;

-- 平均分在 80~90 之间的学生，降序排列
SELECT student_id, AVG(score)
FROM score
GROUP BY student_id
HAVING AVG(score) >= 80 AND AVG(score) <= 90
ORDER BY AVG(score) DESC;

-- ---------- 9.4 WHERE 过滤原始数据 ----------
-- 6月15日语文考试中分数 > 80 的记录
SELECT student_id, score
FROM score
WHERE exam_date = '2026-06-15' AND `subject` = '语文' AND score > 80;


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  10. 多表联查（JOIN）                                         ║
-- ║  INNER JOIN：只返回匹配记录    LEFT JOIN：左表全保留          ║
-- ║  RIGHT JOIN：右表全保留        表别名提高可读性               ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ---------- 10.1 INNER JOIN — 交集 ----------
SELECT s.name, c.score
FROM student s JOIN score c ON s.id = c.student_id;

-- ---------- 10.2 LEFT JOIN — 左表全保留 ----------
SELECT s.name, c.score, c.score
FROM student s LEFT JOIN score c ON s.id = c.student_id;

-- ---------- 10.3 RIGHT JOIN — 右表全保留 ----------
SELECT s.name, c.score
FROM student s RIGHT JOIN score c ON s.id = c.student_id;

-- 查询成绩 > 80 分的学生姓名
-- ON 是连接条件，在 JOIN 时过滤；
-- WHERE 是查询条件，在连接后过滤。
-- LEFT JOIN 配 ON 时保留左表全部，配 WHERE 时会退化成 INNER JOIN。
select s.name 
from student s left join score c on s.id = c.student_id
where c.score > 80;

select s.name 
from student s join score c on s.id = c.student_id
where c.score > 80;

-- 查询没有成绩记录的学生
select s.name 
from student s left join score c on s.id = c.student_id
where c.student_id is null;

-- ---------- 10.4 JOIN + GROUP BY — 联表后分组统计 ----------

-- 所有学生姓名 + 总分（含无成绩，用 LEFT JOIN）
SELECT s.name, SUM(c.score)
FROM student s LEFT JOIN score c ON s.id = c.student_id
GROUP BY s.name;

-- 有成绩的学生姓名 + 总分（用 INNER JOIN）
SELECT s.name, SUM(c.score)
FROM student s JOIN score c ON s.id = c.student_id
GROUP BY s.name;

-- 统计每个学生的平均分
SELECT s.name, AVG(c.score) as avg_score
FROM student s LEFT JOIN score c ON s.id = c.student_id
GROUP BY s.id;


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  11. 子查询（必须用括号包裹）                                 ║
-- ║  注意：子查询中不要使用外层表的别名！                         ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ---------- 11.1 WHERE 子查询 — 比平均分高的记录 ----------
SELECT s.name, c.score
FROM student s JOIN score c ON s.id = c.student_id
WHERE c.score > (SELECT AVG(score) FROM score);

-- ---------- 11.2 HAVING 子查询 — 比张三总分高的学生 ----------
SELECT s.name, SUM(c.score)
FROM student s JOIN score c ON s.id = c.student_id
GROUP BY s.name
HAVING SUM(c.score) > (SELECT SUM(score) FROM score WHERE student_id = 1);

-- ---------- 11.3 IN 子查询 — 查询有成绩记录的学生 ----------
SELECT id, name
FROM student
where id in (select student_id from score);

-- ---------- 11.4 EXISTS 子查询 — 查询有成绩记录的学生 ----------
-- SELECT 1 是 EXISTS 的标准写法——因为 EXISTS 只关心"有没有结果"，不关心具体值
-- 写 SELECT 1 比 SELECT * 更高效（不用取实际数据）
select id, name 
from student s
where EXISTS(select 1 from score where student_id = s.id);

-- 子查询结果集小用 IN，外层表小用 EXISTS。
-- IN 先执行子查询再匹配，EXISTS 对外层每行执行子查询，找到就停。

-- ---------- 11.5 FROM 子查询 — 查询平均分大于80的学生 ----------
-- 子查询必须有别名（MySQL 要求派生表必须有名字）
-- 子查询里的列要有别名，外层才能引用（比如 AVG(score) AS avg_score）
select * from (
	select s.name, AVG(c.score) as avg_score 
	from student s left join score c on s.id = c.student_id
	group by s.name
) as a_s
where a_s.avg_score > 80;


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  12. 索引操作                                                 ║
-- ║  CREATE INDEX / SHOW INDEX / EXPLAIN                         ║
-- ╚══════════════════════════════════════════════════════════════╝

-- ---------- 12.1 创建索引 ----------
-- 语法：CREATE INDEX 索引名 ON 表名(字段名)
CREATE INDEX idx_student    ON score(student_id);
CREATE INDEX idx_student_id ON score(student_id);

-- ---------- 12.2 查看索引 ----------
SHOW INDEX FROM score;

-- ---------- 12.3 EXPLAIN 分析执行计划 ----------

-- 走索引：type=ref, key=idx_student_id
EXPLAIN SELECT * FROM score WHERE student_id = 1;

-- 索引失效：LIKE '%1' 左模糊 → type=ALL, key=NULL（全表扫描）
EXPLAIN SELECT * FROM score WHERE student_id LIKE '%1';


-- ╔══════════════════════════════════════════════════════════════╗
-- ║  13. 事务控制                                                 ║
-- ║  BEGIN / COMMIT / ROLLBACK                                   ║
-- ║  MySQL 默认隔离级别：REPEATABLE-READ                         ║
-- ╚══════════════════════════════════════════════════════════════╝

USE study;

-- ---------- 13.1 查看隔离级别 ----------
SELECT @@transaction_isolation;

-- ---------- 13.2 数据重置（练习前恢复初始值） ----------
BEGIN;
UPDATE account SET blance = 100 WHERE name = 'A';
COMMIT;

-- ---------- 13.3 转账事务 — BEGIN + ROLLBACK ----------
-- A 扣 50、B 加 50，验证后回滚
BEGIN;
UPDATE account SET blance = blance - 50 WHERE name = 'A';
UPDATE account SET blance = blance + 50 WHERE name = 'B';
SELECT * FROM account;     -- 查看中间状态
ROLLBACK;                  -- 回滚，数据恢复
SELECT * FROM account;     -- 确认已恢复


-- ================================================================
--  END
--  练习时间：2026年7月2日 - 7月11日
--  涵盖：DDL / 约束 / DML / DQL / 聚合分组 / JOIN / 子查询 / 索引 / 事务
-- ================================================================
