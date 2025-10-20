package com.ironhack.phones;

public class PhoneDriver {
    public static void main(String[] args) {

        // Instantiate some phones
        Phone iphone = new Phone("iPhone 16 Pro", 1399.99);
        Phone samsung = new Phone("Samsung Galaxy S24", 999.99);
        Phone xiaomi = new Phone("Xiaomi 14", 799.99);

        // Show prices before and after discount
        System.out.println("=== BLACK FRIDAY SALE ===");
        System.out.println(iphone.getBrand() + ": before " + iphone.getPrice() + "€, after discount " + iphone.getDiscountedPrice() + "€");
        System.out.println(samsung.getBrand() + ": before " + samsung.getPrice() + "€, after discount " + samsung.getDiscountedPrice() + "€");
        System.out.println(xiaomi.getBrand() + ": before " + xiaomi.getPrice() + "€, after discount " + xiaomi.getDiscountedPrice() + "€");

        // Cancel discount
        Phone.cancelDiscount();

        System.out.println("\n=== AFTER BLACK FRIDAY ===");
        System.out.println(iphone.getBrand() + ": price " + iphone.getDiscountedPrice() + "€");
        System.out.println(samsung.getBrand() + ": price " + samsung.getDiscountedPrice() + "€");
        System.out.println(xiaomi.getBrand() + ": price " + xiaomi.getDiscountedPrice() + "€");
    }
}
