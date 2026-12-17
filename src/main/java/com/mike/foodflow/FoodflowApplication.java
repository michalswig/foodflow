package com.mike.foodflow;

import com.mike.foodflow.calculator.DefaultPriceCalculator;
import com.mike.foodflow.calculator.PriceCalculator;
import com.mike.foodflow.delivery.Courier;
import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.discount.HappyHoursDiscount;
import com.mike.foodflow.model.*;
import com.mike.foodflow.observer.EmailNotifier;
import com.mike.foodflow.observer.KitchenDisplay;
import com.mike.foodflow.observer.OrderObserver;
import com.mike.foodflow.observer.SmsNotifier;
import com.mike.foodflow.printer.ReceiptPrinter;
import com.mike.foodflow.repository.InMemoryOrder;
import com.mike.foodflow.repository.OrderRepository;
import com.mike.foodflow.service.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.List;

@SpringBootApplication
public class FoodflowApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodflowApplication.class, args);

        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false, 1500);
        MenuItem colaDrink = new Drink("Cola", BigDecimal.valueOf(70), 300, 1500);
        MenuItem comboSet = new ComboSet(List.of(chickenDish, colaDrink));

        OrderItem chickens = new OrderItem(chickenDish, 3);
        OrderItem colas = new OrderItem(colaDrink, 2);
        OrderItem combosets = new OrderItem(comboSet, 2);

        DiscountPolicy discount = new HappyHoursDiscount(Clock.systemDefaultZone());
        DeliveryMethod delivery = new Courier();

        Order order = new Order(List.of(chickens, colas, combosets), discount, delivery);
        OrderRepository repo = new InMemoryOrder();
        PriceCalculator calculator = new DefaultPriceCalculator();
        List<OrderObserver> observers = List.of(new EmailNotifier(), new KitchenDisplay(), new SmsNotifier());
        OrderService service = new OrderService(repo, calculator, observers);
        Order placeOrder = service.placeOrder(order);


        ReceiptPrinter printer = new ReceiptPrinter(calculator);
        printer.printReceipt(placeOrder);


    }

}
