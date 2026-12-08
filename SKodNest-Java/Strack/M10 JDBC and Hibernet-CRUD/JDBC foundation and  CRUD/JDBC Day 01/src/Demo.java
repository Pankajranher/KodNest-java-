import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;


public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			// Step 1
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded.....");
			
			// Step 2 
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kodnest", "root", "Mysql@096411");
			System.out.println("Connection Established.....");
			
			// step 3
			Statement stmt = con.createStatement();
			
			// Step 4
			String sql = "select * from student";
			ResultSet rs = stmt.executeQuery(sql);
			System.out.println("Query executed_and Recieved result");
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
