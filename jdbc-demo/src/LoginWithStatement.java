import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class LoginWithStatement {
    public static void main(String[] args) {
        // ========== 信息准备 ==========
        String url = "jdbc:mysql://localhost:3306/study2?useSSL=false&serverTimezone=Asia/Shanghai";
        String username = "root";
        String password = "246579";  // ← 改成你的 MySQL root 密码

        String inputUser = "admin";
        String inputPwd = "'or'1'='1";

        // ========== 1. 注册驱动 ==========
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("[1] 驱动注册成功");
        } catch (ClassNotFoundException e) {
            System.out.println("[1] 驱动注册失败：找不到驱动类，检查 jar 包是否导入");
            e.printStackTrace();
            return;
        }

        //这三个变量声明在 try 之前，而不是 try 里面。
        // 原因是：finally 块需要访问它们来关闭资源。
        // 如果声明在 try 里面，finally 块的作用域看不到它们，编译就报错。
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // ========== 2. 获取连接 ==========
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("[2] 数据库连接成功");

            // ========== 3. 创建执行对象 ==========
            stmt = conn.createStatement();
            System.out.println("[3] Statement 创建成功");

            // ========== 4. 执行 SQL ==========
            String sql = "SELECT * FROM user WHERE username='" + inputUser + "' AND password='"+ inputPwd +"'";
            //executeQuery 专用于 SELECT 语句，返回 ResultSet
            //executeUpdate(sql) → INSERT/UPDATE/DELETE
            rs = stmt.executeQuery(sql);
            if (rs.next()) {
                System.out.println("登录成功,欢迎" + rs.getString("username"));
            } else {
                // 没查到 → 登录失败
                System.out.println("登录失败");
            }
        } catch (Exception e) {
            System.out.println("执行过程中出错：");
            e.printStackTrace();
        } finally {
            // ========== 6. 释放资源（倒序关闭） ==========
            //为什么倒序关闭（rs → stmt → conn）？ 
            // 因为它们是依赖关系：ResultSet 依赖 Statement，Statement 依赖 Connection。
            // 就像穿衣服脱衣服——先脱外套再脱内衣，不能反过来。
            if (rs != null) {
                try { rs.close(); } catch (Exception e) { e.printStackTrace(); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (Exception e) { e.printStackTrace(); }
            }
            if (conn != null) {
                try { conn.close(); } catch (Exception e) { e.printStackTrace(); }
            }
            System.out.println("[6] 资源已释放");
        }
    }

}
