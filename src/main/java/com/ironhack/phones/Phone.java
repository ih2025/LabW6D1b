package com.ironhack.phones;

public class Phone {

    private String brand;
    private double price;

    // Static variable for discount
    private static double discount = 0.2; // 20%

    // Constructor
    public Phone(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    // Method to get discounted price
    public double getDiscountedPrice() {
        return price - (price * discount);
    }

    // Method to cancel discount (set discount to 0)
    public static void cancelDiscount() {
        discount = 0;
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }
}
