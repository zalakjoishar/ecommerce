package com.learn.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.ecommerce.entities.Product;
import com.learn.ecommerce.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@GetMapping
	public ResponseEntity<List<Product>> fetchproducts(){
		return ResponseEntity.ok(productService.allProduct());
	}
	
	@PostMapping
	public ResponseEntity<Product> addProduct(@RequestBody Product pro){
		return new ResponseEntity<Product>(productService.addProduct(pro),HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> getProductById(@PathVariable int id){
		return new ResponseEntity<Product>(productService.getById(id),HttpStatus.FOUND);
	}
	
	@PostMapping("/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product pro){
		return new ResponseEntity<Product>(productService.updateProduct(id, pro),HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable int id){
		productService.deleteById(id);
	}
	
	@GetMapping("/p/{id}")
	public ResponseEntity<List<Product>> findByprice(@PathVariable int price, int id){
		return new ResponseEntity<List<Product>>(productService.findByprice(price, id),HttpStatus.FOUND);
	}
}
