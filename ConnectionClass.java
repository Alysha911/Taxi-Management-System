package taxi_booking;
import java.sql.*;
public class ConnectionClass {
Connection con;
Statement stmt;
	
	
	ConnectionClass(){
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/taxi_booking", "root", "root");
			stmt=con.createStatement();
			if(con.isClosed()) {
				System.out.println("yes");
			}
			else {
				System.out.println("no");
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
	public static void main(String [] args) {
		new ConnectionClass();
	}
	
	
	
}

