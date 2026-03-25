package com.example.cart;

import java.util.List;

public class ShoppingCart {

    public static double calculateItemTotal(double price, int quantity) {
        return price * quantity;
    }

    public static double calculateCartTotal(List<Item> items) {
        return items.stream()
                .mapToDouble(i -> calculateItemTotal(i.getPrice(), i.getQuantity()))
                .sum();
    }
}
