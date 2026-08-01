package student_system.operation;

import student_system.manager.StudentManager;

import java.util.Scanner;

public class ExitOperation implements Operation{
    public void execute(StudentManager manager, Scanner scanner){
        System.out.println("感谢使用，再见");

        scanner.close();

        System.exit(0);
    }
}
