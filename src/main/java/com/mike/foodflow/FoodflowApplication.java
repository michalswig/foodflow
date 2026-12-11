package com.mike.foodflow;

import com.mike.foodflow.model.ComboSet;
import com.mike.foodflow.model.Dish;
import com.mike.foodflow.model.Drink;
import com.mike.foodflow.model.MenuItem;
import com.mike.foodflow.observer.EmailNotifier;
import com.mike.foodflow.observer.KitchenDisplay;
import com.mike.foodflow.observer.OrderEventPublisher;
import com.mike.foodflow.observer.SmsNotifier;
import com.mike.foodflow.service.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class FoodflowApplication {

    public static void main(String[] args) {
        SpringApplication.run(FoodflowApplication.class, args);
        MenuItem chickenDish = new Dish("Chicken", BigDecimal.valueOf(35), false);
        MenuItem greensDish = new Dish("Greens", BigDecimal.valueOf(20), true);
        MenuItem steakDish = new Dish("Steak", BigDecimal.valueOf(70), false);

        MenuItem colaDrink = new Drink("Cola", BigDecimal.valueOf(70), 300);
        MenuItem waterDrink = new Drink("Water", BigDecimal.valueOf(20), 250);
        MenuItem wineDrink = new Drink("Wine", BigDecimal.valueOf(170), 750);

        MenuItem comboSet = new ComboSet(List.of(colaDrink, greensDish));

        List<MenuItem> order = new ArrayList<>();
        order.add(chickenDish);
        order.add(greensDish);
        order.add(colaDrink);
        order.add(steakDish);
        order.add(greensDish);
        order.add(waterDrink);
        order.add(wineDrink);
        order.add(comboSet);

        MenuItem kidsSet = new ComboSet(order);

        System.out.println(kidsSet.getDescription());
        System.out.println(kidsSet.getPrice());

        OrderEventPublisher publisher = new OrderEventPublisher();
        publisher.addObserver(new EmailNotifier());
        publisher.addObserver(new SmsNotifier());
        publisher.addObserver(new KitchenDisplay());

        OrderService orderService = new OrderService(publisher);




    }

}
