package com.sample.testMVCAPP.Repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.testMVCAPP.Models.Product;


@Repository
public interface ProductsRepo extends JpaRepository<Product, Integer> {

}
