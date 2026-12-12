package com.mike.foodflow;

import com.mike.foodflow.delivery.Courier;
import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.discount.DiscountPolicy;
import com.mike.foodflow.discount.HappyHoursDiscount;
import com.mike.foodflow.model.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class FoodflowApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodflowApplication.class, args);

        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false);
        MenuItem colaDrink = new Drink("Cola", BigDecimal.valueOf(70), 300);
        MenuItem comboSet = new ComboSet(List.of(chickenDish, colaDrink));

        OrderItem chickens = new OrderItem(chickenDish, 3);
        OrderItem colas = new OrderItem(colaDrink, 2);
        OrderItem combosets = new OrderItem(comboSet, 2);

        DiscountPolicy discount = new HappyHoursDiscount(BigDecimal.valueOf(0.15), Clock.systemDefaultZone());
        DeliveryMethod delivery = new Courier();

        Order order = new Order(List.of(chickens, colas, combosets), discount, delivery);
        BigDecimal discountBonus = discount.apply(order);
        BigDecimal deliveryCost = delivery.getCost(order);



    }

}
