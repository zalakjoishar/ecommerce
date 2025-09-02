package com.learn.ecommerce.projection;

import org.springframework.beans.factory.annotation.Value;

public interface ProductProjection {
	int getId();
	String getName();
	int getPrice();
	default double getDiscountedPrice() {
		return this.getPrice()*0.8;
	}
	@Value("#{target.category?.name}")
	String getCategory();
}