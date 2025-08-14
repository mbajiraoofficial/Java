import java.sql.*;

public class CheckConnection {

	public static void main(String[] args) {
		try {
			String url="jdbc:mysql://localhost:3306/testdb";
			String userid="root";
			String pwd="123456";
			
			Connection conn=DriverManager.getConnection(url,userid,pwd);
			System.out.println("Connected");
			
			String query="create table Velhicles(id int auto_increment primary key,model varchar(20),makeYear int)";
			Statement stmt= conn.createStatement();
			stmt.executeUpdate(query);
			System.out.println("Table Created Successfully!");
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}

	}

}
