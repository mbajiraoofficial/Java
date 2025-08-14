package com.sample.DAL;

import java.sql.*;

import com.sample.Models.*;

public class ProductOperations {
	public static Connection conn=DBConnections.getConnection();

	public static boolean AddProduct(Product prod)
	{
		try {
			String query="insert into products(name,price) values(?,?)";
			PreparedStatement stmt=conn.prepareStatement(query);
			stmt.setString(1, prod.getName());
			stmt.setFloat(2, prod.getPrice());
			
			return stmt.executeUpdate()>0;
			
		}
		catch(Exception ex)
		{
			System.out.println("Exception Occured While Adding Product"+ex);
		}
		return false;
	}
	
	public static ResultSet GetAllProducts()
	{
		try {
			PreparedStatement stmt= conn.prepareStatement("select * from products");
			return stmt.executeQuery();
		}
		catch(Exception ex)
		{
			System.out.println("Exception Occured While Adding Product"+ex);
		}
		return null;
	}
	
	public static boolean UpdateProduct(Product prod)
	{
		try
		{
			String query="update products set name=?,price=? where id=?";
			PreparedStatement stmt=conn.prepareStatement(query);
			stmt.setString(1, prod.getName());
			stmt.setFloat(2, prod.getPrice());
			stmt.setInt(3, prod.getId());
			return stmt.executeUpdate()>0;
		}
		catch(Exception ex)
		{
			System.out.println("Exception Occured While Updating Product"+ex);
		}
		return false;
	}
	
	public static boolean DeleteProduct(int id)
	{
		try
		{
			String query="delete from  products where id=?";
			PreparedStatement stmt=conn.prepareStatement(query);
			stmt.setInt(1, id);
			return stmt.executeUpdate()>0;
		}
		catch(Exception ex)
		{
			System.out.println("Exception Occured While Deleting Product"+ex);
		}
		return false;
	}
}
