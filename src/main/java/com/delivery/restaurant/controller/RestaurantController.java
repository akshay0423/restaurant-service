package com.delivery.restaurant.controller;

import com.delivery.restaurant.model.MenuItem;
import com.delivery.restaurant.model.Restaurant;
import com.delivery.restaurant.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/restaurants")
@Tag(name = "Restaurant Management", description = "Public API for browsing restaurants and menus")
public class RestaurantController {

    private final RestaurantService restaurantService;

    @Autowired
    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping
    @Operation(summary = "List all restaurants", description = "Get a paginated list of restaurants with filters.")
    public Page<Restaurant> getAllRestaurants(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) Boolean isOpen,
            @PageableDefault(size = 20) Pageable pageable) {
        return restaurantService.getAllRestaurants(city, cuisine, isOpen, pageable);
    }

    @PostMapping
    @Operation(summary = "Create a new restaurant")
    public ResponseEntity<Restaurant> createRestaurant(@RequestBody Restaurant restaurant) {
        Restaurant created = restaurantService.createRestaurant(restaurant);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get restaurant by ID")
    public Restaurant getRestaurantById(@PathVariable Long id) {
        return restaurantService.getRestaurantById(id);
    }

    @GetMapping("/{restaurantId}/menu")
    @Operation(summary = "Get a restaurant's menu", description = "Get a paginated list of menu items for a specific restaurant.")
    public Page<MenuItem> getRestaurantMenu(
            @PathVariable Long restaurantId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean isAvailable,
            @PageableDefault(size = 20) Pageable pageable) {
        return restaurantService.getMenuForRestaurant(restaurantId, category, isAvailable, pageable);
    }

    @PostMapping("/{restaurantId}/menu")
    @Operation(summary = "Add a new menu item")
    public ResponseEntity<MenuItem> addMenuItem(
            @PathVariable Long restaurantId,
            @RequestBody MenuItem menuItem) {
        MenuItem created = restaurantService.addMenuItem(restaurantId, menuItem);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
}