package com.sample.testMVCAPP.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sample.testMVCAPP.Models.Product;
import com.sample.testMVCAPP.Repos.ProductsRepo;


@Repository
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	ProductsRepo repo;

	@Override
	public Product Save(Product prod) {
		return repo.save(prod);
	}

	@Override
	public Optional<Product> getById(int id) {
		return repo.findById(id);
	}

	@Override
	public Iterable<Product> getAll() {
		return repo.findAll();
	}

	@Override
	public void Delete(int id) {
		repo.deleteById(id);

	}

}
