package com.sample.testMVCAPP.Services;

import java.util.Optional;

import com.sample.testMVCAPP.Models.Product;

public interface ProductService {
	Product Save(Product prod);
	Optional<Product> getById(int id);
	Iterable<Product> getAll();
	void Delete(int id);
}
