package com.example.marketplace.model;

public class OrdersDTO {
    private int orderId;
    private String productName;
    private String description;
    private int quantity;
    private int price;
    private String status;

    public OrdersDTO(int Id, String n, String d, int q, int p, String s) {
        this.orderId = Id;
        this.productName = n;
        this.description = d;
        this.quantity = q;
        this.price = p;
        this.status = s;
    }

    public int getOrderId() { return orderId; }
    public String getProductName() { return productName; }
    public String getDescription() { return description; }
    public int getQuantity() { return quantity; }
    public int getPrice() {return price; }
    public String getStatus() { return status; }
}
