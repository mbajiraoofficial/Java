import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC_SP {

	public static void main(String[] args) {
try {
			
			String url="jdbc:mysql://localhost:3306/testdb";
			String userid="root";
			String pwd="123456";
			
			Connection conn=DriverManager.getConnection(url,userid,pwd);
			System.out.println("Connected");
			
			CallableStatement stmt= conn.prepareCall("{call LoginValidate(?,?)}");
			stmt.setString(1, "admin");
			stmt.setString(2, "123456");
			
			ResultSet rs= stmt.executeQuery();
			while(rs.next())
			{
				System.out.println(rs.getString(1));
			}
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}

	}

}
