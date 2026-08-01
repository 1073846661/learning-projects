package student_system.manager;

import student_system.exception.StudentOperationException;
import student_system.model.Student;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<Student>();

    public StudentManager() {}

    //增
    public boolean addStudent(Student student) {
            //existsByStudentId() 这个方法就已经遍历了所有学生来判断学号是否存在
            if (existsByStudentId(student.getStudentId())) {
                throw new StudentOperationException("添加失败：学号已存在");
            }

        /*String name1 = null;
        String name2 = "";
        String name3 = "   ";
        String name4 = "张三";

        isBlank()：null、空字符串、只有空格 → 都返回 true
        只有真正有内容 → 返回 false*/
            if (student.getName() == null || student.getName().isBlank()) {
                    throw new StudentOperationException("添加失败：姓名不能为空");
            }

            if (student.getAge() < 18 || student.getAge() > 60) {
                    throw new StudentOperationException("添加失败：年龄必须在18~60之间");
            }

            students.add(student);
            return true;
    }

    //删
    public boolean deleteByStudentId(String studentId) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                System.out.println("删除的学生信息为：" + students.get(i));
                students.remove(i);
                return true;
            }
        }
        throw new StudentOperationException("未找到该学号，删除失败");
    }

    //改
    public void updateStudent(String studentId, String studentName,int newAge,String newMajor) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                students.get(i).setName(studentName);
                students.get(i).setAge(newAge);
                students.get(i).setMajor(newMajor);
                return;
            }
        }
        throw new StudentOperationException("未找到该学号，修改失败！");
    }

    //查
    public Student findStudentId(String studentId) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                return students.get(i);
            }
        }
        throw new StudentOperationException("未找到该学号的学生！");
    }

    public ArrayList<Student> findAll() {
        //返回 new ArrayList<>(students) → 外部获得的是副本，只能读取当前数据，无法影响原列表。这是保护性拷贝。
        return new ArrayList<>(students);
    }

    public boolean existsByStudentId(String studentId) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                return true;
            }
        }
        return false;
    }

    public HashMap<String,Integer> countByMajor(){
        HashMap<String,Integer> result = new HashMap<>();

        for (Student student : students) {
            String major = student.getMajor();

            if (result.containsKey(major)) {
                result.put(major,result.get(major)+1);
            }else {
                result.put(major,1);
            }
        }
        return result;
    }

    public ArrayList<Student> findByName(String keyword) {
        ArrayList<Student> result = new ArrayList<>();

        for (Student student : students) {
            String name = student.getName();

            if (name.contains(keyword)) {
                result.add(student);
            }
        }
        return result;
    }

    //对象 -> 字符串 -> 文件 的转换(序列化)
    public void saveToFile(String filename) throws IOException {
        //写在 try(...) 括号里的对象，在代码块执行完毕后（无论正常结束还是报错），都会自动调用 close() 关闭流，再也不用手动去关了，完美防止内存泄漏
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Student student : students) {
                // 按格式写入：学号,姓名,年龄,专业（示例：1001,张三,20,计算机
                writer.write(student.getStudentId() + "," + student.getName() + "," + student.getAge() + "," + student.getMajor());
                writer.newLine(); // 换行,调用 newLine() 换行。newLine() 比 直接写 \n 更好，因为它会自动适配当前操作系统
            }
        }
    }

    // 文件 -> 字符串 -> 对象 的转换(反序列化)
    public void loadFromFile(String filename) throws IOException {
        students.clear(); // 清空现有数据,防止出现重复数据或者旧数据没删干净的情况
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            //读一行赋给 line，如果 line 不是 null，就继续循环
            while ((line = reader.readLine()) != null) {
                //用 split(",") 把刚才读到的一行字符串，按照逗号切开，存入一个字符串数组
                String[] parts = line.split(",");
                //防御性编程。检查切开后的数组长度是不是 4。如果文件里有一行是空行，或者格式错了只有 3 个字段，就不处理它，防止下一步数组越界报错
                if (parts.length == 4) {
                    //parts[0] 是学号，parts[1] 是姓名，parts[3] 是专业，它们都是 String，直接传入
                    //parts[2] 是年龄，在文件里它是字符串 "20"，但 Student 对象的构造方法需要的是 int。所以必须用 Integer.parseInt() 把字符串转成整数
                    Student student = new Student(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]);
                    students.add(student);
                }
            }
        }
    }

}
