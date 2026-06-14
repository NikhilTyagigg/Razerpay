package com.nihkilpaay.razorpay.common.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Money {
    private String currency;
    private int amountUnits;
    private Money(String currency, int amountUnits) {
        this.currency = currency;
        this.amountUnits = amountUnits;
    }

    public Money() {

    }

    public static Money of(String currency, int amountUnits) {
        return new Money(currency, amountUnits);
    }
    public static Money inr(int amountUnits)
    {
       return new Money("INR", amountUnits);
    }
    public Money add(Money other)
    {
        if(!this.currency.equals(other.currency))
        {
            throw new IllegalArgumentException("Currency mismatch");
        }
        return new Money(this.currency, this.amountUnits + other.amountUnits);
    }
    public Money subtract(Money other)
    {
        if(!this.currency.equals(other.currency)){
            throw new IllegalArgumentException("Currency mismatch");
        }
        return new Money(this.currency, this.amountUnits - other.amountUnits);
    }

}
