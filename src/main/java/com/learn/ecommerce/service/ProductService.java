package com.learn.ecommerce.service;

import java.util.List;

import com.learn.ecommerce.entities.Product;

public interface ProductService {
	Product addProduct(Product p);
	Product getById(int id);
	Product updateProduct(int id, Product p);
	List<Product> allProduct();
	void deleteById(int id);
	List<Product> findByprice(int price, int id);
}
