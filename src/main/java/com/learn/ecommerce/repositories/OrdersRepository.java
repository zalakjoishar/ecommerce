package com.learn.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.learn.ecommerce.entities.Orders;

@RepositoryRestResource(path = "orders")
public interface OrdersRepository extends JpaRepository<Orders, Integer> {

}
