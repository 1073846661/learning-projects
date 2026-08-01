package student_system.operation;

import student_system.exception.StudentOperationException;
import student_system.manager.StudentManager;

import java.util.Scanner;

public class UpdateOperation implements Operation{
    public void execute(StudentManager manager, Scanner scanner){
        System.out.println("--- 修改学生信息 ---");
        System.out.print("请输入要修改的学生的学号：");
        String id = scanner.next();
        System.out.print("请输入新的姓名：");
        String newName = scanner.next();
        System.out.print("请输入新的年龄：");
        int newAge = scanner.nextInt();
        System.out.print("请输入新的专业：");
        String newMajor = scanner.next();

        try{
            manager.updateStudent(id,newName,newAge,newMajor);
            System.out.println("修改成功");
        }catch (StudentOperationException e){
            System.out.println(e.getMessage());
        }
    }
}
