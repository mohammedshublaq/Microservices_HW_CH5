package com.HW_CH5.HW_CH5;

public class Product {
    public String id;
    public String name;
    public double price;
    public int quantity;

    public Product() {} 
    
    public Product(String id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}