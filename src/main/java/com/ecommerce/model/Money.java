package com.ecommerce.model;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

public final class Money {
    private final BigDecimal amount;
    private final Currency currency;

    public Money(BigDecimal amount, Currency currency){
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(currency, "Currency cannot be null");

        if(amount.signum() < 0){
        throw new IllegalArgumentException("Amount cannot be negative");
        }
        this.amount = amount;
        this.currency = currency;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public Currency getCurrency(){
        return currency;
    }

    public Money add(Money other){
        Objects.requireNonNull(other, "Other money cannot be null");

        if(!currency.equals(other.currency)){
            throw new IllegalArgumentException("Cannot add different currencies");
        }

        return new Money(amount.add(other.amount), currency);
    }

    public Money multiply(int quantity){

        if(quantity < 0){
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        return new Money(amount.multiply(BigDecimal.valueOf(quantity)), currency);
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if(!(obj instanceof Money other)){
            return false;
        }

        return amount.compareTo(other.amount) == 0 && currency.equals(other.currency);
    }

    public int hashcode(){
        return Objects.hash(amount.stripTrailingZeros(), currency);
    }

    @Override
    public String toString(){
        return currency.getCurrencyCode() + " "+ amount;
    }
}
