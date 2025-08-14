import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Types;

public class JDBC_SP1 {

	public static void main(String[] args) {
			try {
			
			String url="jdbc:mysql://localhost:3306/storedb";
			String userid="root";
			String pwd="123456";
			
			Connection conn=DriverManager.getConnection(url,userid,pwd);
			System.out.println("Connected");
			
			CallableStatement stmt= conn.prepareCall("{call AddNumbers(?,?,?)}");
			stmt.setInt(1, 456);
			stmt.setInt(2, 2345);
			stmt.registerOutParameter(3, Types.INTEGER);
			stmt.executeQuery();
			
			int Result=stmt.getInt(3);
			System.out.println(Result);
			
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}


	}

}
