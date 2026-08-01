import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

public class LoginWithPreparedStatement {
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
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            // ========== 2. 获取连接 ==========
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("[2] 数据库连接成功");

            // ========== 4. 执行 SQL ==========
            String sql = "SELECT * FROM user WHERE username=? AND password=?";
            //① prepareStatement(sql) 发送模板，MySQL 解析结构并锁定
            pstmt = conn.prepareStatement(sql);
            //② setString() 传参，参数是纯数据不参与解析
            pstmt.setString(1, inputUser);
            pstmt.setString(2, inputPwd);
            //executeQuery() 不传 SQL，因为阶段1已发送
            rs = pstmt.executeQuery();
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
            if (pstmt != null) {
                try { pstmt.close(); } catch (Exception e) { e.printStackTrace(); }
            }
            if (conn != null) {
                try { conn.close(); } catch (Exception e) { e.printStackTrace(); }
            }
            System.out.println("[6] 资源已释放");
        }
    }

}
