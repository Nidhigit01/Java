package com.ecommerce.payment;

import com.ecommerce.model.Money;

public class UpiPayment implements PaymentMethod{

    private final String upiId;

    public UpiPayment(String upiId){
        if(upiId == null || !upiId.contains("@")){
            throw new IllegalArgumentException("Invalid UPI ID");
        }
        this.upiId = upiId;
    }

    @Override
    public boolean pay(Money amount){
        System.out.println("Processing UPI payment of "+amount);

        System.out.println("Payment processed using UPI");
        return true;
    }

    @Override
    public String getPaymentType(){
        return "UPI";
    }
}
