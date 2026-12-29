package com.ecommerce.model;

public class Product {
    private final int productId;
    private String productName;
    private Money price;
    private String category;

    //Parameterized constructor
    public Product(int productId, String productName, Money price, String category){
        if(productId <= 0){
            throw new IllegalArgumentException("Product ID must be positive");
        }
        this.productId = productId;
        setProductName(productName);
        setPrice(price);
        setCategory(category);
    }

    //Overloaded constructor
    public Product(int productId, String productName, Money price){
        this(productId, productName, price, "General");
    }

    public int getProductId(){
        return productId;
    }

    public String getProductName(){
        return productName;
    }

    public Money getPrice(){
        return price;
    }
    public String getCategory(){
        return category;
    }

    public void setProductName(String productName){
        if(productName == null || productName.isBlank()){
            throw new IllegalArgumentException("Product name cannot be empty");
        }

        this.productName = productName;
    }

    public void setPrice(Money price){
        if(price == null){
            throw new IllegalArgumentException("Price cannot be null or negative");
        }
        this.price = price;
    }

    public void setCategory(String category){
        if(category == null || category.isBlank()){
            throw new IllegalArgumentException("Category cannot be empty");
        }

        this.category = category;
    }

}
