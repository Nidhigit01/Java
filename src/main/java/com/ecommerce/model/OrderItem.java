package com.ecommerce.model;

import java.util.Objects;

public class OrderItem {

    private final Product product;
    private final int quantity;
    private final Money unitPrice;

    public OrderItem(Product product, int quantity){
        this.product = Objects.requireNonNull(product, "Product cannot be null");

        if(quantity <= 0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        this.quantity = quantity;
        //capture the price at purchase time
        this.unitPrice = product.getPrice();

    }

    public Product getProduct(){
        return product;
    }

    public int getQuantity(){
        return quantity;
    }

    public Money getUnitPrice(){
        return unitPrice;
    }

    public Money getSubtotal(){
        return unitPrice.multiply(quantity);
    }
}
