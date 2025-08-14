package com.sample.DAL;
import java.sql.*;
import java.time.LocalDateTime;

import com.sample.Models.*;

public class AccountsOperations {
	public static Connection conn=DBConnections.getConnection();	
	
	public static boolean Signup(User user)
	{
		try {
			String query="insert into users(fullname,userid,password,createdon) values(?,?,?,?)";
			PreparedStatement stmt=conn.prepareStatement(query);
			stmt.setString(1, user.getFullName());
			stmt.setString(2, user.getUserId());
			stmt.setString(3, user.getPassword());
			stmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
			
			if(stmt.executeUpdate()>0)
			{
				return true;
			}
		}
		catch(Exception ex)
		{
			System.out.println("Exception Occured while Signup Operation");
			System.out.println(ex);
		}
		return false;
		
	}
	
	public static boolean Login(UserLogin lg)
	{
		try {
			String query="select count(*) from users where userid=? and password=?";
			PreparedStatement stmt=conn.prepareStatement(query);
			stmt.setString(1, lg.getUserId());
			stmt.setString(2, lg.getPassword());
			
			ResultSet rs=stmt.executeQuery();
			int count=0;
			if(rs.next())
			{
				count=rs.getInt(1);
			}
			if(count>0)
			{
				return true;
			}
		}
		catch(Exception ex)
		{
			System.out.println("Exception Occured while Login Operation");
			System.out.println(ex);
		}
		return false;
	}
	
}
