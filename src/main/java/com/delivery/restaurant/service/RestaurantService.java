package com.delivery.restaurant.service;

import com.delivery.restaurant.dto.ValidateItemRequestDTO;
import com.delivery.restaurant.dto.ValidateItemResponseDTO;
import com.delivery.restaurant.exception.ResourceNotFoundException;
import com.delivery.restaurant.model.MenuItem;
import com.delivery.restaurant.model.Restaurant;
import com.delivery.restaurant.repository.MenuItemRepository;
import com.delivery.restaurant.repository.RestaurantRepository;
import com.delivery.restaurant.repository.RestaurantSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;

    @Autowired
    public RestaurantService(RestaurantRepository restaurantRepository, MenuItemRepository menuItemRepository) {
        this.restaurantRepository = restaurantRepository;
        this.menuItemRepository = menuItemRepository;
    }

    public Page<Restaurant> getAllRestaurants(String city, String cuisine, Boolean isOpen, Pageable pageable) {
        Specification<Restaurant> spec = Specification.where(RestaurantSpecification.hasCity(city))
                .and(RestaurantSpecification.hasCuisine(cuisine))
                .and(RestaurantSpecification.isOpen(isOpen));
        return restaurantRepository.findAll(spec, pageable);
    }

    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id: " + id));
    }

    public Restaurant createRestaurant(Restaurant restaurant) {
        if (restaurant.getMenuItems() != null && !restaurant.getMenuItems().isEmpty()) {
            for (MenuItem item : restaurant.getMenuItems()) {
                item.setRestaurant(restaurant);
            }
        }
        return restaurantRepository.save(restaurant);
    }

    public Page<MenuItem> getMenuForRestaurant(Long restaurantId, String category, Boolean isAvailable, Pageable pageable) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new ResourceNotFoundException("Restaurant not found with id: " + restaurantId);
        }

        Specification<MenuItem> spec = Specification.where(RestaurantSpecification.forRestaurant(restaurantId))
                .and(RestaurantSpecification.hasCategory(category))
                .and(RestaurantSpecification.isAvailable(isAvailable));

        return menuItemRepository.findAll(spec, pageable);
    }

    public MenuItem addMenuItem(Long restaurantId, MenuItem menuItem) {
        Restaurant restaurant = getRestaurantById(restaurantId);
        menuItem.setRestaurant(restaurant);
        return menuItemRepository.save(menuItem);
    }

    public ValidateItemResponseDTO validateItemsForOrder(ValidateItemRequestDTO request) {
        Restaurant restaurant = getRestaurantById(request.getRestaurantId());

        List<Long> itemIds = request.getItems().stream()
                .map(ValidateItemRequestDTO.Item::getItemId)
                .toList();

        Map<Long, MenuItem> foundItemsMap = menuItemRepository.findByItemIdIn(itemIds)
                .stream()
                .collect(Collectors.toMap(MenuItem::getItemId, Function.identity()));

        ValidateItemResponseDTO response = new ValidateItemResponseDTO();
        response.setRestaurantId(restaurant.getRestaurantId());
        response.setRestaurantIsOpen(restaurant.getIsOpen());

        List<ValidateItemResponseDTO.ValidatedItem> validatedItems = request.getItems().stream()
                .map(reqItem -> {
                    MenuItem dbItem = foundItemsMap.get(reqItem.getItemId());
                    ValidateItemResponseDTO.ValidatedItem validatedItem = new ValidateItemResponseDTO.ValidatedItem();
                    validatedItem.setItemId(reqItem.getItemId());
                    validatedItem.setQuantity(reqItem.getQuantity());

                    if (dbItem == null) {
                        validatedItem.setExists(false);
                    } else {
                        validatedItem.setExists(true);
                        validatedItem.setName(dbItem.getName());
                        validatedItem.setPrice(dbItem.getPrice());
                        validatedItem.setIsAvailable(dbItem.getIsAvailable());
                        validatedItem.setFromCorrectRestaurant(dbItem.getRestaurant().getRestaurantId().equals(restaurant.getRestaurantId()));
                    }
                    return validatedItem;
                }).toList();

        response.setItems(validatedItems);

        boolean allValid = restaurant.getIsOpen() && validatedItems.stream()
                .allMatch(item -> item.getExists() && item.getIsAvailable() && item.getFromCorrectRestaurant());

        response.setAllItemsValid(allValid);

        return response;
    }
}