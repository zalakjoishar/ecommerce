package com.learn.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.ecommerce.entities.Product;
import com.learn.ecommerce.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductRepository productRepository;

	@Override
	public Product addProduct(Product p) {
		if (p==null) {
			throw new IllegalArgumentException("product should not be null");
		}
		return productRepository.save(p);
	}

	@Override
	public Product getById(int id) {
		Product product = productRepository.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
		return product;
	}

	@Override
	public Product updateProduct(int id, Product p) {
		Product fetchProduct = productRepository.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
		fetchProduct.setName(p.getName());
		fetchProduct.setDescription(p.getDescription());
		fetchProduct.setPrice(p.getPrice());
		Product product = productRepository.save(fetchProduct);
		return product;
	}

	@Override
	public List<Product> allProduct() {
		return productRepository.findAll();
	}

	@Override
	public void deleteById(int id) {
		Product product = productRepository.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
		productRepository.delete(product);
	}

	@Override
	public List<Product> findByprice(int price, int id) {
		return productRepository.findByPriceLessThan(price);
	}

}
