package com.trae.mybatisplusdemo;

import com.trae.mybatisplusdemo.entity.Student;
import com.trae.mybatisplusdemo.mapper.StudentMapper;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@MapperScan("com.trae.mybatisplusdemo.mapper")  // 告诉 MyBatis-Plus 去这个包下扫描 Mapper 接口
public class MybatisPlusDemoApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(MybatisPlusDemoApplication.class, args);
        // 1. 启动 Spring Boot 容器
        // 2. 阶段1在这里发生：扫描 @MapperScan 包，反射读 Student，注入 SQL 模板

        StudentMapper mapper = ctx.getBean(StudentMapper.class);
        // 3. 从容器拿到 MP 动态生成的 StudentMapper 实现类

        // === 跑通第一个查询：一行代码查全表，对比你上周 JDBC 的 6 步！ ===
        System.out.println("\n========== selectList 查询结果 ==========");
        mapper.selectList(null).forEach(System.out::println);
        // 4. 阶段2发生：调 selectList → 取模板 → PreparedStatement 执行 → 返回 List<Student>
        // 5. forEach 遍历打印每个 Student（自动调 toString）

        System.out.println("========== 查询完毕，共 " + mapper.selectCount(null) + " 条 ==========\n");
        // 6. selectCount 也是 BaseMapper 自带的，等价于 SELECT COUNT(*) FROM student

        // 查询完关闭容器退出（仅用于跑通验证；以后做 Web 应用时删掉这行，让应用保持运行）
        ctx.close();
    }
}
