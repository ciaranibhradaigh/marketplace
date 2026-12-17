package com.example.marketplace.model;
import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ID;

    private String name;
    private char sex;
    private int age;
    private int price;
    private boolean hidden = false;
    private String imagePath;

    public Product(int id, String n, char s, int a, int p, boolean h, String path) {
        ID = id;
        name = n;
        sex = s;
        age = a;
        price = p;
        hidden = h;
        imagePath = path;
    }

    public Product() {}

    public int getID() { return ID;}
    public void setID(int ID) { this.ID = ID; }

    public String getName() { return name; }
    public void setName(String newName) { this.name = newName; }

    public char getSex() {
        return sex;
    }
    public void setSex(char sex) {
        this.sex = sex;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    public boolean isHidden() { return hidden; }
    public void setHidden(boolean hidden) { this.hidden = hidden; }

    public String getImagePath() { return imagePath;}
    public void setImagePath(String imagePath) { this.imagePath = imagePath;}

}
