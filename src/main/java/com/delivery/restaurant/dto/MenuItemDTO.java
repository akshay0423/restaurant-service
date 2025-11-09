package com.delivery.restaurant.dto;

import java.math.BigDecimal;
import java.util.Objects;

public class MenuItemDTO {
    private Long itemId;
    private String name;
    private String category;
    private BigDecimal price;
    private Boolean isAvailable;

    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean available) { isAvailable = available; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MenuItemDTO that = (MenuItemDTO) o;
        return Objects.equals(itemId, that.itemId) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemId, name);
    }
}