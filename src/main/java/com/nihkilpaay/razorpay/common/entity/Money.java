package com.nihkilpaay.razorpay.common.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode
public class Money {
    private String currency;
    private int amountUnits;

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
