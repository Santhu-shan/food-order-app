package com.food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FoodOrderTest {

    @Test
    void testInvalid() {
        assertEquals("Invalid Order", FoodOrder.processOrder(0));
    }

    @Test
    void testPlaced() {
        assertEquals("Order Placed", FoodOrder.processOrder(2));
    }

    @Test
    void testPreparing() {
        assertEquals("Preparing", FoodOrder.processOrder(4));
    }

    @Test
    void testBulk() {
        assertEquals("Bulk Order Processing", FoodOrder.processOrder(10));
    }
}