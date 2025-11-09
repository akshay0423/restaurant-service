package com.delivery.restaurant.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class ValidateItemResponseDTO {
    private Long restaurantId;
    private boolean restaurantIsOpen;
    private boolean allItemsValid;
    private List<ValidatedItem> items;

    public Long getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Long restaurantId) { this.restaurantId = restaurantId; }
    public boolean isRestaurantIsOpen() { return restaurantIsOpen; }
    public void setRestaurantIsOpen(boolean restaurantIsOpen) { this.restaurantIsOpen = restaurantIsOpen; }
    public boolean isAllItemsValid() { return allItemsValid; }
    public void setAllItemsValid(boolean allItemsValid) { this.allItemsValid = allItemsValid; }
    public List<ValidatedItem> getItems() { return items; }
    public void setItems(List<ValidatedItem> items) { this.items = items; }

    public static class ValidatedItem {
        private Long itemId;
        private Integer quantity;
        private String name;
        private BigDecimal price;
        private boolean exists;
        private boolean isAvailable;
        private boolean fromCorrectRestaurant;

        public Long getItemId() { return itemId; }
        public void setItemId(Long itemId) { this.itemId = itemId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
        public boolean getExists() { return exists; }
        public void setExists(boolean exists) { this.exists = exists; }
        public boolean getIsAvailable() { return isAvailable; }
        public void setIsAvailable(boolean available) { isAvailable = available; }
        public boolean getFromCorrectRestaurant() { return fromCorrectRestaurant; }
        public void setFromCorrectRestaurant(boolean fromCorrectRestaurant) { this.fromCorrectRestaurant = fromCorrectRestaurant; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ValidatedItem that = (ValidatedItem) o;
            return Objects.equals(itemId, that.itemId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(itemId);
        }
    }
}