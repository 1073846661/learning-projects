package student_system.operation;

import student_system.exception.StudentOperationException;
import student_system.manager.StudentManager;
import student_system.model.Student;

import java.util.Scanner;

public class FindByIdOperation implements Operation{
    public void execute(StudentManager manager, Scanner scanner){
        System.out.println("--- 按学号查找学生 ---");
        System.out.print("请输入要查找的学号：");
        String id = scanner.next();

        try {
            Student s = manager.findStudentId(id);
            System.out.println(s);
        }catch (StudentOperationException e){
            System.out.println(e.getMessage());
        }
    }
}
