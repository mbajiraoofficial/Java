package com.sample.MVCDemo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.*;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sample.MVCDemo.Models.Product;

@Controller
@RequestMapping("/products")
public class ProductsController {

	public static List<Product> products=new ArrayList<Product>();
	public static int productId=1;
	static {
		products.add(new Product(productId++,"Test Product-1",4500));
		products.add(new Product(productId++,"Test Product-2",6000));
		products.add(new Product(productId++,"Test Product-3",7300));
		products.add(new Product(productId++,"Test Product-4",2200));
		products.add(new Product(productId++,"Test Product-5",4500));
	}
	
	@GetMapping
	public String getAllProducts(Model model)
	{
		model.addAttribute("productlist",products);
		return "dashboard";
	}
	
	@GetMapping("/add")
	public String ShowProductForm(Model model)
	{
		model.addAttribute("product",new Product());
		return "productform";
	}
	
	@PostMapping("/add")
	public String AddProduct(@ModelAttribute("product") Product prod)
	{
		System.out.println(prod);
		prod.setId(productId++);
		products.add(prod);
		return "redirect:/products/";
	}
	
	
	@GetMapping("/delete/{id}")
	public String DeleteProduct(@PathVariable int id)
	{
		products.removeIf(p->p.getId()==id);
		return "redirect:/products/";
	}
	
	
	@GetMapping("/edit/{id}")
	public String ShowEditProductForm(@PathVariable int id,Model model)
	{
		for(Product prod:products)
		{
			if(prod.getId()==id)
			{
				model.addAttribute("product",prod);
				break;
			}
		}
		
		return "productform";
	}
	
	@PostMapping("/update")
	public String UpdateProduct(@ModelAttribute("product") Product prod)
	{
		for(Product product:products )
		{
			if(product.getId()==prod.getId())
			{
				product.setName(prod.getName());
				product.setPrice(prod.getPrice());
				break;
			}
		}
		return "redirect:/products/"; 
	}
}
