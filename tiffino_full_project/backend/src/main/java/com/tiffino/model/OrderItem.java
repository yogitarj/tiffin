package com.tiffino.model;

import jakarta.persistence.*;

@Entity
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long foodItemId;
    private String name;
    private Integer quantity;
    private Double price;

    // getters/setters
    public Long getId(){return id;}
    public Long getFoodItemId(){return foodItemId;}
    public String getName(){return name;}
    public Integer getQuantity(){return quantity;}
    public Double getPrice(){return price;}
    public void setId(Long id){this.id=id;}
    public void setFoodItemId(Long foodItemId){this.foodItemId=foodItemId;}
    public void setName(String name){this.name=name;}
    public void setQuantity(Integer quantity){this.quantity=quantity;}
    public void setPrice(Double price){this.price=price;}
}
