package com.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vishal.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long>{
	
	public Cart findByCustomerId(Long UserId);
	
}
