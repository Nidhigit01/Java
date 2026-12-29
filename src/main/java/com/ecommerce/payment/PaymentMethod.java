package com.ecommerce.payment;

import com.ecommerce.model.Money;

public interface PaymentMethod {

    boolean pay(Money amount);

    String getPaymentType();

}
