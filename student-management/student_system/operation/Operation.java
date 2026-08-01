package student_system.operation;

import student_system.manager.StudentManager;

import java.util.Scanner;

public interface Operation {
    void execute(StudentManager manager, Scanner scanner);
}
