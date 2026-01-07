package com.vishal.request;

import com.vishal.model.Address;

import lombok.Data;

@Data
public class OrderRequest {
	private Long restaurantId;
	private Address deliveryAddress;
}
