package com.learn.ecommerce.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {
	@Id
	private int id;
	@Column(nullable = false,length=20)
	private String name;
	@Column(nullable = false,length=200)
	private String description;
	private int price;
	@ManyToOne
	@JsonManagedReference
	@JsonIgnore
	private Category category;
	@ManyToMany(mappedBy = "products")
	private List<Orders> orders;
}
