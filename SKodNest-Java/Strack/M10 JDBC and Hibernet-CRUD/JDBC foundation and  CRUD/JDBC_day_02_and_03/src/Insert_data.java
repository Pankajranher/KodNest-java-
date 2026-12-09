import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Insert_data {
    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement ps = null;
        Scanner sc = new Scanner(System.in);

        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest";
        String user = "root";
        String pwd = "Mysql@096411";

        String sql = "insert into Employe values(?, ?, ?, ?)";

        try {
            Class.forName(dpath);

            con = DriverManager.getConnection(url, user, pwd);

            ps = con.prepareStatement(sql);

            System.out.println("Enter id, Ename, Gender and Salary");

            int id = sc.nextInt();
            String name = sc.next();
            String gender = sc.next();
            int salary = sc.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setInt(4, salary);

            int nora = ps.executeUpdate();

            System.out.println(nora + " Rows Inserted");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
                if (sc != null) sc.close();

            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
