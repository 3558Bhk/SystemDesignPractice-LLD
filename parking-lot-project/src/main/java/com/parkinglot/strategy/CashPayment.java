package com.parkinglot.strategy;

public class CashPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid Rs." + amount + " via CASH");
        return true;
    }
}
