package com.food;

public class FoodOrder {

    public static String processOrder(int items) {
        if (items <= 0)
            return "Invalid Order";
        else if (items <= 2)
            return "Order Placed";
        else if (items <= 5)
            return "Preparing";
        else
            return "Bulk Order Processing";
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Food Order System Running...");

        while (true) {
            Thread.sleep(10000);
        }
    }
}