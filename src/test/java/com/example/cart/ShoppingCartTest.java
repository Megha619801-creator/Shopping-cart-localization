package com.example.cart;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShoppingCartTest {

    @Test
    void testCalculateItemTotal() {
        double result = ShoppingCart.calculateItemTotal(10.0, 5);
        assertEquals(50.0, result, 0.0001);
    }

    @Test
    void testCalculateCartTotal() {
        List<Item> items = List.of(
                new Item(10.0, 2), // 20
                new Item(5.0, 4)   // 20
        );
        double result = ShoppingCart.calculateCartTotal(items);
        assertEquals(40.0, result, 0.0001);
    }
}
