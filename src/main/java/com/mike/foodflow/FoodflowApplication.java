package com.mike.foodflow;

import com.mike.foodflow.calculator.DefaultPriceCalculator;
import com.mike.foodflow.calculator.PriceCalculator;
import com.mike.foodflow.delivery.Courier;
import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.discount.PercentageDiscount;
import com.mike.foodflow.model.*;
import com.mike.foodflow.observer.EmailNotifier;
import com.mike.foodflow.observer.KitchenDisplay;
import com.mike.foodflow.observer.OrderObserver;
import com.mike.foodflow.observer.SmsNotifier;
import com.mike.foodflow.payment.BlikPayment;
import com.mike.foodflow.payment.PaymentFactory;
import com.mike.foodflow.printer.ReceiptPrinter;
import com.mike.foodflow.repository.InMemoryOrder;
import com.mike.foodflow.repository.OrderRepository;
import com.mike.foodflow.service.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class FoodflowApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodflowApplication.class, args);

        MenuItem pizzaItem = new Dish("pizza", BigDecimal.valueOf(32), true, 400);
        MenuItem pizzaCheese = new ExtraCheese(pizzaItem);
        MenuItem pizza = new ExtraSauce(pizzaCheese);
        MenuItem smallCola = new Drink("smallCola", BigDecimal.valueOf(8), 330, 350);
        MenuItem largeCola = new Drink("largeCola", BigDecimal.valueOf(10), 1000, 1050);
        MenuItem familySet = new ComboSet(List.of(pizza, pizza, largeCola));

        OrderItem colaOrder = new OrderItem(smallCola, 1);
        OrderItem familySetOrder = new OrderItem(familySet, 1);

        DiscountPolicy discount = new PercentageDiscount(BigDecimal.valueOf(0.1));
        DeliveryMethod delivery = new Courier();

        Order order = new Order(List.of(colaOrder, familySetOrder), discount, delivery);
        OrderRepository repo = new InMemoryOrder();
        PriceCalculator calculator = new DefaultPriceCalculator();
        List<OrderObserver> observers = List.of(new EmailNotifier(), new KitchenDisplay(), new SmsNotifier());
        OrderService service = new OrderService(repo, calculator, observers);
        Order placeOrder = service.placeOrder(order);
        service.checkout(placeOrder.getId(), PaymentFactory.create("BLIK", null, "123456"));
        service.advanceStatus(placeOrder.getId());
        service.advanceStatus(placeOrder.getId());
        service.advanceStatus(placeOrder.getId());

        ReceiptPrinter printer = new ReceiptPrinter(calculator);
        printer.printReceipt(placeOrder);


    }

}