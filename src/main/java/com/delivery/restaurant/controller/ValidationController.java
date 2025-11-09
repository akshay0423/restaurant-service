package com.delivery.restaurant.controller;

import com.delivery.restaurant.dto.ValidateItemRequestDTO;
import com.delivery.restaurant.dto.ValidateItemResponseDTO;
import com.delivery.restaurant.service.RestaurantService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/internal/validation")
@Tag(name = "Internal Validation", description = "Internal API for service-to-service communication")
public class ValidationController {

    private final RestaurantService restaurantService;

    @Autowired
    public ValidationController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @PostMapping("/check-items")
    @Operation(summary = "Validate items for an order",
            description = "Called by Order Service. Checks restaurant status and item availability/pricing.")
    public ValidateItemResponseDTO validateItemsForOrder(
            @Valid @RequestBody ValidateItemRequestDTO request,
            @RequestHeader(value = "X-Correlation-ID", required = false) String correlationId) {
        return restaurantService.validateItemsForOrder(request);
    }
}