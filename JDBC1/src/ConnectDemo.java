import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConnectDemo {

	public static void main(String[] args) {
		try {
			String url="jdbc:mysql://localhost:3306/testdb";
			String userid="root";
			String pwd="123456";
			
			Connection conn=DriverManager.getConnection(url,userid,pwd);
			System.out.println("Connected");
			
				
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}


	}

}
