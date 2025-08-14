package com.sample.BAL;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sample.DAL.ProductOperations;
import com.sample.Models.*;

public class Products {
	
	public static String Insert(Product prod)
	{
		if(prod.getName().length()>0 &&
				prod.getPrice()>0)
		{
			if(ProductOperations.AddProduct(prod))
			{
				return "Product Details Saved Successfully!";
			}
			else {
				return "Unable to Save data";
			}
		}
		else {
			return "Name/Price is Missing";
		}
	}
	public static String Update(Product prod)
	{
		if(prod.getName().length()>0 &&
				prod.getPrice()>0 &&
				prod.getId()>0)
		{
			if(ProductOperations.UpdateProduct(prod))
			{
				return "Product Details Saved Successfully!";
			}
			else {
				return "Unable to Save data";
			}
		}
		else {
			return "Name/Price/Id is Missing";
		}
	}

	public static String Delete(int id)
	{
		if(id>0)
		{
			if(ProductOperations.DeleteProduct(id))
			{
				return "Product Details Deleted Successfully!";
			}
			else {
				return "Unable to Delete Product";
			}
		}
		else {
			return "Id is Missing";
		}
	}
	
	public static List<Product> GetData()
	{
		List<Product> products=new ArrayList<Product>();
		ResultSet rs=ProductOperations.GetAllProducts();
		if(rs!=null)
		{
			try {
			while(rs.next())
			{
				Product prod=new Product();
				prod.setId(rs.getInt(1));
				prod.setName(rs.getString(2));
				prod.setPrice(rs.getFloat(3));
				products.add(prod);
			}
			}
			catch(Exception e)
			{
				
			}
		}
		
		return products;
	}

}
