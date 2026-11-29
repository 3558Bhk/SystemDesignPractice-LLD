package com.parkinglot.strategy;

public class UpiPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid Rs." + amount + " via UPI");
        return true;
    }
}
