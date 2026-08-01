package com.trae.mybatisplusdemo;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.trae.mybatisplusdemo.entity.Student;
import com.trae.mybatisplusdemo.mapper.StudentMapper;
import com.trae.mybatisplusdemo.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class StudentMapperTest {
    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentMapper studentMapper;

    @Test
    void testInsert(){
        Student student = new Student();

        student.setName("测试用户");
        student.setPhone("13900000999");
        student.setAge(99);
        student.setGender("男");

        int rows = studentMapper.insert(student);

        System.out.println("影响行数：" + rows);
        System.out.println("插入后的id：" + student.getId());
    }

    @Test
    void testSelectById(){
        Student student = studentMapper.selectById(20L);
        System.out.println("查询结果：" + student);
    }

    @Test
    void testUpdateById(){
        Student student = new Student();

        student.setId(20L);
        student.setName("韩梅梅");

        int rows  = studentMapper.updateById(student);
        System.out.println("影响行数：" + rows);
    }

    @Test
    void testDeleteById(){
        int rows = studentMapper.deleteById(18L);
        System.out.println("影响行数：" + rows);
    }

    @Test
    void testQueryWrapperGt(){
        QueryWrapper<Student> wrapper = new QueryWrapper<>();
        wrapper.gt("age", 20);
        List<Student> list = studentMapper.selectList(wrapper);
        System.out.println(list);
    }

    @Test
    void testLambdQueryWrapper(){
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.and(w -> w.between(Student::getAge, 18, 25).eq(Student::getGender, "男")).or( w2 -> w2.likeRight(Student::getName, "李"));
        List<Student> list = studentMapper.selectList(wrapper);
        System.out.println(list);
    }

    @Test
    void testSelectPage(){
        Page<Student> page = new Page<>(2, 5);
        Page<Student> result = studentMapper.selectPage(page,null);
        System.out.println("总记录：" + result.getTotal());
        System.out.println("总页数：" + result.getPages());
        System.out.println("当前页数：" + result.getRecords());
    }

    @Test
    void testServiceSave(){
        Student s = new Student();
        s.setName("Service测试");
        s.setPhone("13899998888");
        s.setAge(25);
        s.setGender("女");
        boolean ok = studentService.save(s);
        System.out.println("保存结果：" + ok + ", id：" + s.getId());
    }

    @Test
    void testTransaction(){
        Student s1 = new Student();
        s1.setName("学生甲");
        s1.setPhone("13600000001");
        s1.setAge(20);
        s1.setGender("男");

        Student s2 = new Student();
        s2.setName("学生乙");
        s2.setPhone("13600000001");
        s2.setAge(21);
        s2.setGender("女");

        try {
            studentService.addTwoStudents(s1, s2);
        }catch (Exception e){
            System.out.println("异常：" + e.getMessage());
        }
    }

    @Test
    void testSearchStudents(){
        // 调用 1：三个条件全传
        Page<Student> r1 = studentService.searchStudents(1, 5, 20, "男", "张");
        System.out.println("全传条件：" + r1.getRecords().size() + "条");

        //调用2：只传minAge，其他传null
        Page<Student> r2 = studentService.searchStudents(1, 5, 20, null, null);
        System.out.println("只传年龄：" + r2.getRecords().size() + "条");

        // 调用 3：全传 null（退化成纯分页）
        Page<Student> r3 = studentService.searchStudents(1, 5, null, null, null);
        System.out.println("无条件：" + r3.getRecords().size() + " 条");
    }

    @Test
    void testAddstudent(){
        Student student = new Student();
        student.setName("华强");
        student.setPhone("13900000999");
        student.setAge(333);
        student.setGender("男");

        boolean result = studentService.addstudent(student);

        System.out.println("新增结果：" + result);
    }

    @Test
    void testAddStudentDuplicate() {
        Student student = new Student();
        student.setName("瓜老板");
        student.setPhone("13800000001");  // 张三的号，已存在
        student.setAge(222);
        student.setGender("男");

        boolean result = studentService.addstudent(student);

        System.out.println("重复手机号新增结果：" + result);
        // 期望 false，且日志里不应该出现 INSERT 语句（只有 SELECT COUNT）
    }

    @Test
    void testImportStudents(){
        List<Student> list =new ArrayList<>();

        Student s1 = new Student();
        s1.setName("辣椒素");
        s1.setPhone("13850000000");
        s1.setAge(18);
        s1.setGender("女");
        list.add(s1);

        Student s2 = new Student();
        s2.setName("辣椒素1");
        s2.setPhone("13856000000");
        s2.setAge(18);
        s2.setGender("女");
        list.add(s2);

        Student s3 = new Student();
        s3.setName("辣椒素2");
        s3.setPhone("13800000001");
        s3.setAge(18);
        s3.setGender("女");
        list.add(s3);

        try {
            boolean result = studentService.importStudents(list);
            System.out.println("导入结果：" + result);
        }catch (Exception e){
            System.out.println("导入抛异常了：" +e.getClass().getSimpleName());
            System.out.println("异常信息：" + e.getMessage());
        }

        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getPhone, "13850000000");
        Long count = studentMapper.selectCount(wrapper);
        System.out.println("s1 是否残留：" + count);
    }
}
