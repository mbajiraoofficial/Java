package com.sample.testMVCAPP.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.sample.testMVCAPP.Models.Product;
import com.sample.testMVCAPP.Services.ProductService;

@Controller
@RequestMapping("/products")
public class ProductsController {
	
	@Autowired
	ProductService serv;
	
	@GetMapping()
    public String list(Model model) {
        model.addAttribute("products", serv.getAll());
        return "dashboard";
    }
	
	 @GetMapping("/add")
	    public String createForm(Model model) {
	        model.addAttribute("product", new Product());
	        return "save";
	    }

	 @PostMapping("/save")
	    public String save(@ModelAttribute Product product) {
	        serv.Save(product);
	        return "redirect:/products";
	    }
	 
	 
	 @GetMapping("/edit/{id}")
	 public String edit(@PathVariable int id, Model model) {
	     Product product = serv.getById(id).orElse(new Product()); // unwrap
	     model.addAttribute("product", product);
	     return "save";
	 }
	 
	 
	 @GetMapping("/delete/{id}")
	    public String delete(@PathVariable int id) {
	        serv.Delete(id);
	        return "redirect:/products";
	    }
}
