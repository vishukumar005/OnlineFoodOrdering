package com.vishal.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vishal.dto.RestaurantDto;
import com.vishal.model.Address;
import com.vishal.model.Restaurant;
import com.vishal.model.User;
import com.vishal.repository.AddressRepository;
import com.vishal.repository.RestaurantRepository;
import com.vishal.repository.UserRepository;
import com.vishal.request.CreateRestaurantRequest;


@Service
public class RestaurantServiceImp implements RestaurantService{
	
	@Autowired
	private RestaurantRepository restaurantRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	
	
	@Override
	public Restaurant createRestaurant(CreateRestaurantRequest req, User user) {
		Address address = addressRepository.save(req.getAddress());
		Restaurant restaurant = new Restaurant();
		restaurant.setAddress(address);
		restaurant.setContactInformation(req.getContactInformation());
		restaurant.setCuisineType(req.getCuisineType());
		restaurant.setDescription(req.getDescription());
		restaurant.setImages(req.getImages());
		restaurant.setName(req.getName());
		restaurant.setOpeningHours(req.getOpeningHours());
		restaurant.setRegistrationDate(LocalDateTime.now());
		restaurant.setOwner(user);
		
		
		return restaurantRepository.save(restaurant);
	}
	@Override
	public Restaurant updateRestaurant(Long restaurantId, CreateRestaurantRequest updatedRestaurant) throws Exception {
		
		Restaurant restaurant = findRestaurantById(restaurantId);
		
		if(restaurant.getCuisineType() != null) {
			restaurant.setCuisineType(updatedRestaurant.getCuisineType());
		}
		if(restaurant.getDescription() != null) {
			restaurant.setDescription(updatedRestaurant.getDescription());
		}
		if(restaurant.getName() != null) {
			restaurant.setName(updatedRestaurant.getName());
		}
		
		return restaurantRepository.save(restaurant);
	}
	@Override
	public void deleteRestaurant(Long restaurantId) throws Exception {
		
		Restaurant restaurant = findRestaurantById(restaurantId);
		restaurantRepository.delete(restaurant);
	}
	
	@Override
	public List<Restaurant> getAllRestaurant() {
		return restaurantRepository.findAll();
	}
	
	@Override
	public List<Restaurant> searchRestaurant(String keyword) {
		return restaurantRepository.findBySearchQuery(keyword);
	}
	
	
	@Override
	public Restaurant findRestaurantById(Long id) throws Exception {
		Optional<Restaurant> opt = restaurantRepository.findById(id);
		if(opt.isEmpty()) {
			throw new Exception("Restaurant not found with id"+id);
		}
		return opt.get();
	}
	
	@Override
	public Restaurant getRestaurantByUserId(Long userId) throws Exception {
		Restaurant restaurant = restaurantRepository.findByOwnerId(userId);
		if(restaurant == null) {
			throw new Exception("Restaurant not found with owner id"+userId);
		}
		return restaurant;
	}
	
	public RestaurantDto addToFavorites(Long restaurantId, User user) throws Exception {
		Restaurant restaurant = findRestaurantById(restaurantId);
		
		RestaurantDto dto = new RestaurantDto();
		
		dto.setDescription(restaurant.getDescription());
		dto.setImages(restaurant.getImages());
		dto.setTitle(restaurant.getName());
		dto.setId(restaurantId);
		
		boolean alreadyFavorite = user.getFavorites()
	            .stream()
	            .anyMatch(fav -> fav.getId().equals(restaurantId));

	    if (alreadyFavorite) {
	        user.getFavorites()
	            .removeIf(fav -> fav.getId().equals(restaurantId));
	    } else {
	        user.getFavorites().add(dto);
	    }
		userRepository.save(user);
		return dto;
	}
	
	public Restaurant updateRestaurantStatus(Long id) throws Exception {
		Restaurant restaurant = findRestaurantById(id);
		restaurant.setOpen(!restaurant.isOpen());
		return restaurantRepository.save(restaurant);
				
	}
}
