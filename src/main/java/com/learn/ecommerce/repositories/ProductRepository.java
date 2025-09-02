package com.learn.ecommerce.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.learn.ecommerce.entities.Product;
import com.learn.ecommerce.projection.ProductProjection;

@RepositoryRestResource(path = "product", excerptProjection = ProductProjection.class)
public interface ProductRepository extends JpaRepository<Product, Integer> {
	List<Product> findByPriceLessThan(int price);
	List<Product> findByPriceGreaterThan(int price);
	List<Product> findByPriceBetween(int startPrice, int endPrice);
	List<Product> findByOrderByPrice();
	List<Product> findByOrderByPriceDesc();
}
