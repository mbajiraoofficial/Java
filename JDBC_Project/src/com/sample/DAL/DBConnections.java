package com.sample.DAL;

import java.sql.*;

public class DBConnections {
    public static Connection getConnection()
    {
    	String url="jdbc:mysql://localhost:3306/projectdb";
    	String userid="root";
    	String pwd="123456";
    	try
    	{
    	return DriverManager.getConnection(url, userid, pwd);
    	}
    	catch(Exception ex)
    	{
    		ex.printStackTrace();
    		return null;
    	}
    }
}
