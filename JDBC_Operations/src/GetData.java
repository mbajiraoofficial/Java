import java.sql.*;

public class GetData {

	public static void main(String[] args) {
		try {
			
			String url="jdbc:mysql://localhost:3306/testdb";
			String userid="root";
			String pwd="123456";
			
			Connection conn=DriverManager.getConnection(url,userid,pwd);
			System.out.println("Connected");
			
			String query="select * from velhicles";
			
			Statement stmt=conn.createStatement();
			ResultSet rs=stmt.executeQuery(query);
			
			while(rs.next())
			{
				System.out.print(rs.getInt("id"));
				System.out.print("\t");
				System.out.print(rs.getString("model"));
				System.out.print("\t");
				System.out.print(rs.getInt("makeYear"));
				System.out.println();
			}
			
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}

	}

}
