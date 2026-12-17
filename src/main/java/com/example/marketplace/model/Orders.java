package com.example.marketplace.model;
import jakarta.persistence.*;

@Entity
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ID;

    private int userId;
    private int productId;
    private int quantity;
    private int price;
    private String status = "received";


    public Orders(int userId, int productId, int quantity, int price) {
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

    public Orders() {}

    public int getId() { return ID;}
    public int getUserId() { return userId; }
    public int getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public int getPrice() { return price; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

}