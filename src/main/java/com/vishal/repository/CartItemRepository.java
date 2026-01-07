package com.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vishal.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long>{

}
