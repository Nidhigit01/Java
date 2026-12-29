package com.ecommerce.payment;

import com.ecommerce.model.Money;

public class CreditCardPayment implements PaymentMethod{

    private final String cardNumber;

    public CreditCardPayment(String cardNumber){
        if(cardNumber == null || cardNumber.isBlank()){
            throw new IllegalArgumentException("Card number cannot be empty");
        }
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(Money amount){
        System.out.println("Processing credit card payment of "+amount);
        System.out.println("Payment processed using card ending "+cardNumber.substring(Math.max(0,cardNumber.length() - 4)));
        return true;
    }

    @Override
    public String getPaymentType(){
        return "CREDIT_CARD";
    }
}
