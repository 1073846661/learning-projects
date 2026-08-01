package student_system.operation;

import student_system.manager.StudentManager;
import student_system.model.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class FindByNameOperation implements Operation{
    public void execute(StudentManager manager, Scanner scanner){
        System.out.println("请输入关键字：");

        String keyword = scanner.next();

        ArrayList<Student> list = manager.findByName(keyword);

        if (list.size() == 0){
            System.out.println("没有找到匹配的学生");
        }else {
            System.out.println("找到以下学生：");
            for (Student student : list){
                System.out.println(student);
            }
        }

    }
}
