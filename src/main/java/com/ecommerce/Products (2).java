package com.ecommerce;

import java.util.ArrayList;

public class Products {

    private ArrayList<Product> productList = new ArrayList<>();

    public Products() {
        productList.add(new Product(1, "Laptop", 45000));
        productList.add(new Product(2, "Mobile", 15000));
        productList.add(new Product(3, "Headphones", 1500));
        productList.add(new Product(4, "Keyboard", 800));
    }

    public int getProductCount() {
        return productList.size();
    }

    // returns price of the product, or -1 if product is not found
    public double searchProduct(String name) {
        for (Product p : productList) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p.getPrice();
            }
        }
        return -1;
    }
}
