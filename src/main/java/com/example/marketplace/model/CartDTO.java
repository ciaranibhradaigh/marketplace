package com.example.marketplace.model;

public class CartDTO {
    private int productId;
    private String name;
    private int price;
    private int quantity;
    private int subtotal;

    public CartDTO(int id, String name, int price, int quantity, int subtotal) {
        this.productId = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public int getSubtotal() { return subtotal; }
}