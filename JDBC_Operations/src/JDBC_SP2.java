import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class JDBC_SP2 {

	public static void main(String[] args) {
try {
			
			String url="jdbc:mysql://localhost:3306/storedb";
			String userid="root";
			String pwd="123456";
			
			Connection conn=DriverManager.getConnection(url,userid,pwd);
			System.out.println("Connected");
			
			CallableStatement stmt= conn.prepareCall("{call Increment(?)}");
			stmt.setInt(1, 456);
			stmt.registerOutParameter(1, Types.INTEGER);
			stmt.executeQuery();
			
			int Result=stmt.getInt(1);
			System.out.println(Result);
			
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}


	}

}
