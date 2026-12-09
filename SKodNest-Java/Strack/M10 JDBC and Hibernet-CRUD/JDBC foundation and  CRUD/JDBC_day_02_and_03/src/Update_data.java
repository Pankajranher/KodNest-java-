
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Update_data {
    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement ps = null;
        Scanner sc = new Scanner(System.in);

        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest";
        String user = "root";
        String pwd = "Mysql@096411";

        String sql = "update Employe set ename = ? where eid = ?";

        try {
            Class.forName(dpath);

            con = DriverManager.getConnection(url, user, pwd);

            ps = con.prepareStatement(sql);

            System.out.println("Enter id to update name of the Employee");
            int id = sc.nextInt();

            System.out.println("Enter new name");
            String newName = sc.next();

            ps.setString(1, newName);
            ps.setInt(2, id);

            int nora = ps.executeUpdate();

            System.out.println(nora + " Row(s) Updated");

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
