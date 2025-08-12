package com.tiffino.controller;

import com.tiffino.model.Order;
import com.tiffino.model.OrderItem;
import com.tiffino.model.User;
import com.tiffino.repository.OrderRepository;
import com.tiffino.repository.UserRepository;
import com.tiffino.repository.FoodRepository;
import com.tiffino.model.FoodItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired private OrderRepository orderRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private FoodRepository foodRepo;

    @PostMapping public Order place(@RequestBody Map<String,Object> body){
        Integer userId = (Integer) body.get("userId");
        List<Map<String,Object>> items = (List<Map<String,Object>>) body.get("items");
        User user = userRepo.findById(Long.valueOf(userId)).orElseThrow();
        Order order = new Order();
        order.setUser(user);
        double total = 0.0;
        List<OrderItem> orderItems = new ArrayList<>();
        for(Map<String,Object> it : items){
            Integer fid = (Integer) it.get("foodId"); Integer qty = (Integer) it.get("quantity");
            FoodItem f = foodRepo.findById(Long.valueOf(fid)).orElseThrow();
            OrderItem oi = new OrderItem();
            oi.setFoodItemId(f.getId()); oi.setName(f.getName()); oi.setPrice(f.getPrice()); oi.setQuantity(qty);
            orderItems.add(oi);
            total += f.getPrice() * qty;
        }
        order.setItems(orderItems);
        order.setTotal(total);
        return orderRepo.save(order);
    }
}
