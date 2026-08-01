package student_system.operation;

import student_system.exception.StudentOperationException;
import student_system.manager.StudentManager;

import java.util.Scanner;

public class DeleteOperation implements Operation{
    public void execute(StudentManager manager, Scanner scanner){
        System.out.println("--- 删除学生 ---");
        System.out.print("请输入要删除的学号：");
        String id = scanner.next();

        try{
            manager.deleteByStudentId(id);
            System.out.println("删除成功！");
        }catch (StudentOperationException e) {
            System.out.println(e.getMessage());
        }
    }
}
