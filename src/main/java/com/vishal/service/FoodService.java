package com.vishal.service;

import java.util.List;

import com.vishal.model.Category;
import com.vishal.model.Food;
import com.vishal.model.Restaurant;
import com.vishal.request.CreateFoodRequest;

public interface FoodService {
	public Food createFood(CreateFoodRequest req, Category category, Restaurant restarant);
	public void deleteFood(Long foodId) throws Exception;
	
	public List<Food> getRestaurantFood(Long restaurantId, 
			boolean isVegitarain,
			boolean isNonveg, 
			boolean isSeasonal, 
			String foodCategory);
	
	
	public List<Food> searchFood(String keyword);
	public Food findFoodById(Long foodId) throws Exception;
	public Food updateAvailibilityStatus(Long foodId) throws Exception;
}
