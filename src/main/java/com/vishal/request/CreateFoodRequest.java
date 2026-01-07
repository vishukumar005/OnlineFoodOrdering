package com.vishal.request;

import java.util.List;

import com.vishal.model.Category;
import com.vishal.model.IngredientsItem;

import lombok.Data;

@Data
public class CreateFoodRequest {
	private String name;
	private String description;
	private Long price;
	private Category category;
	private List<String> images;
	
	private Long restaurantId;
	private boolean vegetarian;
	private boolean seasional;
	private List<IngredientsItem> ingredients;
	public Long getRestaurantId() {
		// TODO Auto-generated method stub
		return restaurantId;
	}
}
