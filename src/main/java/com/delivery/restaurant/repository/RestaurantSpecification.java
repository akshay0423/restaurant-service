package com.delivery.restaurant.repository;

import com.delivery.restaurant.model.MenuItem;
import com.delivery.restaurant.model.Restaurant;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class RestaurantSpecification {

    public static Specification<Restaurant> hasCity(String city) {
        return (root, query, criteriaBuilder) ->
                city == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("city"), city);
    }

    public static Specification<Restaurant> hasCuisine(String cuisine) {
        return (root, query, criteriaBuilder) ->
                cuisine == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("cuisine"), cuisine);
    }

    public static Specification<Restaurant> isOpen(Boolean isOpen) {
        return (root, query, criteriaBuilder) ->
                isOpen == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("isOpen"), isOpen);
    }

    public static Specification<MenuItem> forRestaurant(Long restaurantId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("restaurant").get("restaurantId"), restaurantId);
    }

    public static Specification<MenuItem> hasCategory(String category) {
        return (root, query, criteriaBuilder) ->
                category == null ? criteriaBuilder.conjunction() : criteriaBuilder.like(root.get("category"), "%" + category + "%");
    }

    public static Specification<MenuItem> isAvailable(Boolean isAvailable) {
        return (root, query, criteriaBuilder) ->
                isAvailable == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("isAvailable"), isAvailable);
    }
}