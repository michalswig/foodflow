package com.mike.foodflow.printer;

import com.mike.foodflow.calculator.DefaultPriceCalculator;
import com.mike.foodflow.calculator.PriceCalculator;
import com.mike.foodflow.model.Order;
import com.mike.foodflow.model.OrderItem;

import java.math.BigDecimal;

public class ReceiptPrinter {
    private final PriceCalculator calculator;

    public ReceiptPrinter(PriceCalculator calculator) {
        this.calculator = calculator;
    }

    public void printReceipt(Order order) {
        System.out.println("zamówienie o id: " + order.getId());
        for (OrderItem item : order.getItems()) {
            System.out.println("ilość: " + item.quantity() + "szt. Opis dania: " + item.menuItem().getDescription() + " cena: " + item.menuItem().getPrice().multiply(BigDecimal.valueOf(item.quantity())));
        }
        BigDecimal totalPrice = calculator.calculate(order);
        System.out.println("Suma produktów: " + order.getCheck() + " zł");
        System.out.println("Rabat " + order.getDiscountPolicy().apply(order) + " zł");
        System.out.println("Koszt dostawy " + order.getDeliveryMethod().getCost(order) + " zł");
        System.out.println("Do zapłaty: " + totalPrice + " zł");
    }
}