import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Demo2 {

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement ps = null;
		Scanner scan = new Scanner(System.in);
		ResultSet res = null;
		
		// Fixed: Replaced comma with a dot
		String depth = "com.mysql.cj.jdbc.Driver"; 
		String url = "jdbc:mysql://localhost:3306/kodnest";
		String user = "root";
		String pwd = "Mysql@096411";
		String sql = "select * from student where sid = ?";
		
		try {
			Class.forName(depth);
			con = DriverManager.getConnection(url, user, pwd);
			ps = con.prepareStatement(sql);
			System.out.println("Enter the Sid to fetch the data");
			int uid = scan.nextInt();
			ps.setInt(1, uid);
			res = ps.executeQuery();
			
			if(res.next()) {
				System.out.println(res.getInt(1) + " " + res.getString(2) + " " + res.getInt(3));
			}
			else {
				System.out.println("Invalid id");
			}
		} // Fixed: Added closing brace for the try block
		catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				// Fixed: Closed in reverse order of opening
				if(res != null) res.close();
				if(ps != null) ps.close();
				if(con != null) con.close();
				if(scan != null) scan.close();
			}
			catch (Exception e2) {
				e2.printStackTrace();
			}
		}
	}	
}
