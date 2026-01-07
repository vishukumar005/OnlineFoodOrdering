package com.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vishal.model.OrderItem;

public interface  OrderitemRepository extends JpaRepository<OrderItem, Long>{
	
}
