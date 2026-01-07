package com.vishal.service;

import com.vishal.model.Cart;
import com.vishal.model.CartItem;
import com.vishal.model.User;
import com.vishal.request.AddCartItemRequest;

public interface CartService {
	public CartItem addItemToCart(AddCartItemRequest req, User user) throws Exception;
	
	public CartItem updateCartItemQuantity(Long cartItemId, int quantity) throws Exception;
	
	public Cart removeItemFromCart(Long cartItemId, String jwt) throws Exception;
	
	public Long calculateCartTotals(Cart cart) throws Exception;
	
	public Cart findCartById(Long id) throws Exception;
	
	public Cart findCartByUserId(Long userId) throws Exception;
	
	public Cart clearCart(Long userId) throws Exception;
}
