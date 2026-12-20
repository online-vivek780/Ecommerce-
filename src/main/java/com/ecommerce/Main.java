package com.ecommerce;

public class Main {

    public static void main(String[] args) {

        Registration registration = new Registration();
        Login login = new Login();
        Products products = new Products();
        Payment payment = new Payment();
        Logout logout = new Logout();

        System.out.println("---- Registration ----");
        System.out.println(registration.register("vivek", "vivek@gmail.com", "pass123"));

        System.out.println("---- Login ----");
        System.out.println(login.login("vivek", "pass123"));

        System.out.println("---- Products ----");
        System.out.println("Total products: " + products.getProductCount());
        System.out.println("Price of Laptop: " + products.searchProduct("Laptop"));

        System.out.println("---- Payment ----");
        System.out.println(payment.pay(45000, "UPI"));

        System.out.println("---- Logout ----");
        System.out.println(logout.logout());
    }
}
