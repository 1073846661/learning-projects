package student_system.operation;

import student_system.exception.StudentOperationException;
import student_system.manager.StudentManager;
import student_system.model.Student;

import java.util.Scanner;

public class AddOperation implements Operation{
    public void execute(StudentManager manager, Scanner scanner){
        System.out.println("--- 添加学生 ---");
        System.out.print("请输入学号：");
        String id = scanner.next();
        System.out.print("请输入姓名：");
        String name = scanner.next();
        System.out.print("请输入年龄：");
        int age = scanner.nextInt();
        System.out.print("请输入专业：");
        String major = scanner.next();

        Student newStudent = new Student(id, name, age, major);

        try {
            boolean success = manager.addStudent(newStudent);
            if (success) {
                System.out.println("添加成功！");
            }
        }catch (StudentOperationException e) {
            //接住异常，打印异常里带过来的错误信息
            System.out.println(e.getMessage());
        }
    }
}
