package student_system;

import student_system.manager.StudentManager;
import student_system.operation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class Main {


    public  static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);
        String filename = "student.dat";// 数据文件名

        // 程序启动时加载数据
        try {
            manager.loadFromFile(filename);
        } catch (IOException e) {
            System.out.println("加载数据失败：" + e.getMessage());
        }


        // 1. 注册各种操作（这就是多态的体现：接口引用指向实现类对象）
        HashMap<Integer, Operation> operations = new HashMap<>();
        operations.put(1, new AddOperation());
        operations.put(2, new DeleteOperation());
        operations.put(3, new UpdateOperation());
        operations.put(4, new FindAllOperation());
        operations.put(5, new FindByIdOperation());
        operations.put(6, new CountByMajorOperation());
        operations.put(7, new FindByNameOperation());
        operations.put(8, new ExitOperation());

        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            Operation op = operations.get(choice);

            // 2. 分发任务（告别臃肿的 switch-case）
            if (op != null) {
                // 把 manager 和 scanner 传给具体的操作类去执行
                op.execute(manager, scanner);
            } else if (choice == 8) {
                try{
                    manager.saveToFile(filename);
                    System.out.println("数据已保存，感谢使用");
                }catch(IOException e){
                    System.out.println("保存数据失败：" + e.getMessage());
                }
                scanner.close();
                System.exit(0);
            }else{
                System.out.println("输入错误，请重新选择！");
            }
        }
    }

    public static void printMenu(){
        System.out.println("===== 学生管理系统 =====");
        System.out.println("1. 添加学生");
        System.out.println("2. 按学号删除");
        System.out.println("3. 按学号修改");
        System.out.println("4. 查询所有学生");
        System.out.println("5. 按学号查找");
        System.out.println("6. 统计各专业人数");
        System.out.println("7. 按姓名模糊查找");
        System.out.println("8. 退出");
        System.out.print("请选择操作：");
    }

    //增
    /*public static void handleAdd(){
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
        boolean success = manager.addStudent(newStudent);
        if (success) {
            System.out.println("添加成功！");
        } else {
            System.out.println("添加失败，学号已存在！");
        }
    }*/

    //删
    /*public static void handleDelete(){
        System.out.println("--- 删除学生 ---");
        System.out.print("请输入要删除的学号：");
        String id = scanner.next();
        boolean success = manager.deleteByStudentId(id);
        if (success) {
            System.out.println("删除成功！");
        } else {
            System.out.println("未找到该学号，删除失败！");
        }
    }*/

    //改
    /*public static void handleUpdate(){
        System.out.println("--- 修改学生信息 ---");
        System.out.print("请输入要修改的学生的学号：");
        String id = scanner.next();
        System.out.print("请输入新的姓名：");
        String newName = scanner.next();
        System.out.print("请输入新的年龄：");
        int newAge = scanner.nextInt();
        System.out.print("请输入新的专业：");
        String newMajor = scanner.next();

        boolean success = manager.updateStudent(id, newName, newAge, newMajor);
        if (success) {
            System.out.println("修改成功！");
        } else {
            System.out.println("未找到该学号，修改失败！");
        }
    }*/

    //查
    /*public static void handleFindById(){
        System.out.println("--- 按学号查找学生 ---");
        System.out.print("请输入要查找的学号：");
        String id = scanner.next();
        Student s = manager.findStudentId(id);
        if (s == null) {
            System.out.println("未找到该学号的学生！");
        } else {
            System.out.println(s);
        }
    }*/

    /*public static void handleFindAll(){
        System.out.println("--- 所有学生信息 ---");
        ArrayList<Student> allStudents = manager.findAll();
        if (allStudents.isEmpty()) {
            System.out.println("暂无学生信息！");
        } else {
            for (Student s : allStudents) {
                System.out.println(s);
            }
        }
    }*/

    /*public static String formatStats(HashMap<String,Integer> map){
        StringJoiner sj = new StringJoiner(", ","","");

        for (String key : map.keySet()) {
            sj.add(key + ":" + map.get(key) + "人");
        }
        return sj.toString();
    }*/

}
