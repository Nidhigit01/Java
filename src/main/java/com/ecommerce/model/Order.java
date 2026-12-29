package com.ecommerce.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Order {

    private final int orderId;
    private final Customer customer;
    private final List<OrderItem> items;

    public Order(int orderId, Customer customer){
        if(orderId <= 0){
            throw new IllegalArgumentException("Order ID must be positive");
        }

        this.orderId = orderId;
        this.customer = Objects.requireNonNull(customer, "Customer cannot be null");
        this.items = new ArrayList<>();
    }

    public int getOrderId(){
        return orderId;
    }

    public Customer getCustomer(){
        return customer;
    }

    public void addItem(OrderItem item){
        Objects.requireNonNull(item, "Order item cannot be null");
        items.add(item);
    }

    public List<OrderItem> getItems(){
        return Collections.unmodifiableList(items);
    }

    public Money calculateTotal(){
        if(items.isEmpty()){
            throw new IllegalStateException("Cannot calculate total for an empty order");
        }

        Money total = items.get(0).getSubtotal();

        for(int i=1;i<items.size();i++){
            total = total.add(items.get(i).getSubtotal());
        }
        return total;
    }
}
