package com.ecommerce.model;

public class Customer {

    private int customerId;
    private String name;
    private String email;

    //constructor
    public Customer(int customerId, String name, String email){
        this.customerId = customerId;
        setName(name);
        setEmail(email);
    }

    //Getter methods
    public int getCustomerId(){
        return customerId;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    //setter methods
    public void setName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Customer name cannot be empty");
        }this.name = name;
    }

    public void setEmail(String email){
        if(email == null || !email.contains("@")){
            throw new IllegalArgumentException("Invalid email address");
        }this.email = email;
    }

    public void displayCustomer(){
        System.out.println("Customer ID: "+ customerId);
        System.out.println("Name: "+ name);
        System.out.println("Email: "+ email);
    }
}
