package com.tiffino.model;

import jakarta.persistence.*;

@Entity
public class FoodItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;

    public FoodItem() {}
    public FoodItem(String name, String description, Double price, String imageUrl){
        this.name=name; this.description=description; this.price=price; this.imageUrl=imageUrl;
    }
    // getters/setters
    public Long getId(){return id;}
    public String getName(){return name;}
    public String getDescription(){return description;}
    public Double getPrice(){return price;}
    public String getImageUrl(){return imageUrl;}
    public void setId(Long id){this.id=id;}
    public void setName(String name){this.name=name;}
    public void setDescription(String description){this.description=description;}
    public void setPrice(Double price){this.price=price;}
    public void setImageUrl(String imageUrl){this.imageUrl=imageUrl;}
}
