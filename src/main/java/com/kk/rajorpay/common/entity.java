package com.kk.rajorpay.common;

import jakarta.persistence.Embeddable;

public class entity {
    @Embeddable
    public static class Money {
        private int amountUnits; // Amount in smallest currency unit (e.g., cents)
        private String currency; // ISO 4217 currency code (e.g., "USD",

        private Money(int amountUnits, String currency) {
            this.amountUnits = amountUnits;
            this.currency = currency;
        }

        public Money of(int units, String currency) {
            return new Money(units, currency);
        }

        public Money inr(int units) {
            return new Money(units, "INR");
        }

        public Money subtractMoney(Money other) {
            if (!this.currency.equals(other.currency)) {
                throw new IllegalArgumentException("Cannot add money with different currencies");
            }
            return new Money(this.amountUnits - other.amountUnits, this.currency);
        }

        public Money addMoney(Money other) {
            if (!this.currency.equals(other.currency)) {
                throw new IllegalArgumentException("Cannot add money with different currencies");
            }
            return new Money(this.amountUnits + other.amountUnits, this.currency);
        }
    }
}
