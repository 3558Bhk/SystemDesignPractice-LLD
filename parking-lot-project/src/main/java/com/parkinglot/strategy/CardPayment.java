package com.parkinglot.strategy;

public class CardPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid Rs." + amount + " via CARD");
        return true;
    }
}
