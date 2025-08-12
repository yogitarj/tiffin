package com.tiffino.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User user;
    private Double total;
    private String status = "PLACED";
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>();

    // getters/setters
    public Long getId(){return id;}
    public User getUser(){return user;}
    public Double getTotal(){return total;}
    public String getStatus(){return status;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public List<OrderItem> getItems(){return items;}
    public void setId(Long id){this.id=id;}
    public void setUser(User user){this.user=user;}
    public void setTotal(Double total){this.total=total;}
    public void setStatus(String status){this.status=status;}
    public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
    public void setItems(List<OrderItem> items){this.items=items;}
}
