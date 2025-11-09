package com.delivery.restaurant.repository;

import com.delivery.restaurant.model.MenuItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long>, JpaSpecificationExecutor<MenuItem> {

    Page<MenuItem> findByRestaurantRestaurantId(Long restaurantId, Pageable pageable);

    List<MenuItem> findByItemIdIn(List<Long> itemIds);
}