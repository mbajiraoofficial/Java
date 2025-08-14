import java.sql.*;
import java.util.Scanner;

public class InsertData {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		try {
			System.out.println("Enter Vehicle Model:");
			String _model=sc.nextLine();
			
			System.out.println("Enter Vehicle Make Year:");
			int _makeYear=sc.nextInt();
			
			String url="jdbc:mysql://localhost:3306/testdb";
			String userid="root";
			String pwd="123456";
			
			Connection conn=DriverManager.getConnection(url,userid,pwd);
			System.out.println("Connected");
			
			String query="insert into velhicles(model,makeYear) values(?,?)";
			
			PreparedStatement stmt=conn.prepareStatement(query);
			stmt.setString(1, _model);
			stmt.setInt(2, _makeYear);
			
			int rowcount=stmt.executeUpdate();
			if(rowcount>0)
			{
				System.out.println("Record Inserted Successfully!");
			}
			else
			{
				System.out.println("Fail to Insert");
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}

	}

}
