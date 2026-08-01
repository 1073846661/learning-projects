package student_system.operation;

import student_system.manager.StudentManager;

import java.util.HashMap;
import java.util.Scanner;
import java.util.StringJoiner;

public class CountByMajorOperation implements Operation {
    @Override
    public void execute(StudentManager manager, Scanner scanner) {
        HashMap<String, Integer> stats = manager.countByMajor();
        StringJoiner sj = new StringJoiner(", ", "", "");
        for (String key : stats.keySet()) {
            sj.add(key + ":" + stats.get(key) + "人");
        }
        System.out.println(sj.toString());
    }
}
