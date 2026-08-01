package student_system.operation;

import student_system.manager.StudentManager;
import student_system.model.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class FindAllOperation implements Operation{
    public void execute(StudentManager manager, Scanner scanner){
        System.out.println("--- 所有学生信息 ---");
        ArrayList<Student> allStudents = manager.findAll();
        if (allStudents.isEmpty()) {
            System.out.println("暂无学生信息！");
        } else {
            for (Student s : allStudents) {
                System.out.println(s);
            }
        }
    }
}
