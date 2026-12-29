package com.ecommerce;

import com.ecommerce.model.*;
import com.ecommerce.payment.CreditCardPayment;
import com.ecommerce.payment.PaymentMethod;
import com.ecommerce.payment.UpiPayment;

import java.math.BigDecimal;
import java.util.Currency;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Customer customer = new Customer(101, "Nidhi", "nidhi@example.com");

        customer.displayCustomer();

        System.out.println("\n Updating customer email...");
        customer.setEmail("nidhi.new@example.com");
        System.out.println("Updated Email: "+ customer.getEmail());


        System.out.println("\n -- Product Details ---");

        Product laptop = new Product(201, "Laptop", new Money(new BigDecimal("55000.00"), Currency.getInstance("INR")), "Electronics");
//        Product invalidProduct = new Product(
//                203,
//                "Mouse",
//                new Money(null, Currency.getInstance("INR")),
//                "Electronics"
//        );
            System.out.println("ID: "+laptop.getProductId());
            System.out.println("Name: "+laptop.getProductName());
            System.out.println("Price: "+laptop.getPrice());
            System.out.println("Category: "+laptop.getCategory());

        Product notebook = new Product(202, "Notebook", new Money(new BigDecimal("100.00"), Currency.getInstance("INR")));

        System.out.println("Notebook Category: "+notebook.getCategory());

        System.out.println("\n--- Money class Test ---");

        Currency inr = Currency.getInstance("INR");
        Money laptopPrice = new Money(new BigDecimal("55000.00"), inr);
        Money mousePrice = new Money(new BigDecimal("500.00"), inr);

        Money total = laptopPrice.add(mousePrice);

        System.out.println("Laptop Price: "+laptopPrice);
        System.out.println("Mouse Price: "+  mousePrice);
        System.out.println("Total: "+ total);

        Money twoMice = mousePrice.multiply(2);
        System.out.println("Two Mice: "+twoMice);

        System.out.println("\n--- Order Test---");

        Customer orderCustomer = new Customer(102, "Nidhi", "nidhi@example.com");

        Currency inrCurrency = Currency.getInstance("INR");
        Product orderLaptop = new Product(301, "Laptop", new Money(new BigDecimal("55000.00"), inrCurrency), "Electronics");
        orderLaptop.setPrice(new Money(new BigDecimal("60000.00"), inrCurrency));
        System.out.println("Updated Product Price: "+ orderLaptop.getPrice());


        Product mouse = new Product(302, "Mouse", new Money(new BigDecimal("500.00"),inrCurrency), "Accessories");
        Product keyboard = new Product(303, "Keyboard", new Money(new BigDecimal("1500.00"), inrCurrency), "Accessories");

        Order order = new Order(1001, orderCustomer);
        order.addItem(new OrderItem(orderLaptop, 1));
        order.addItem(new OrderItem(mouse, 2));
        order.addItem(new OrderItem(keyboard, 1));

        System.out.println("Order ID: "+ order.getOrderId());
        System.out.println("Customer: "+order.getCustomer().getName());
        System.out.println("Original Order Total: "+ order.calculateTotal());

        for(OrderItem item : order.getItems()){
            System.out.println(item.getProduct().getProductName()+ "x" +item.getQuantity()+ "=" +item.getSubtotal());
        }

        System.out.println("Total: "+order.calculateTotal());

        System.out.println("\n---Payment Test---");

        Money paymentAmount = new Money(new BigDecimal("57500.00"), Currency.getInstance("INR"));

        PaymentMethod paymentMethod;
        paymentMethod = new CreditCardPayment("1234567812345678");
        paymentMethod.pay(paymentAmount);
        paymentMethod = new UpiPayment("nidhi@upi");
        paymentMethod.pay(paymentAmount);


    }
}
