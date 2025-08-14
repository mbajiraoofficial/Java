import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateData {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		try {
			System.out.println("Enter Vehicle Id:");
			int _id=sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter Vehicle Model:");
			String _model=sc.nextLine();
			
			System.out.println("Enter Vehicle Make Year:");
			int _makeYear=sc.nextInt();
			
			String url="jdbc:mysql://localhost:3306/testdb";
			String userid="root";
			String pwd="123456";
			
			Connection conn=DriverManager.getConnection(url,userid,pwd);
			System.out.println("Connected");
			
			String query="update velhicles set model=?,makeYear=? where id=?";
			
			PreparedStatement stmt=conn.prepareStatement(query);
			stmt.setString(1, _model);
			stmt.setInt(2, _makeYear);
			stmt.setInt(3, _id);
			
			int rowcount=stmt.executeUpdate();
			if(rowcount>0)
			{
				System.out.println("Record Updated Successfully!");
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
