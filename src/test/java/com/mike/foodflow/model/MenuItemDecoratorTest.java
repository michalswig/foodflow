package com.mike.foodflow.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

class MenuItemDecoratorTest {

    @Test
    void shouldReturnValidPriceGivenManyDecorators() {
        //Given
        MenuItem pizzaItem = new Dish("pizza", BigDecimal.valueOf(32), true, 400);
        MenuItem pizzaCheese = new ExtraCheese(pizzaItem);
        MenuItem pizzaExtraCheeseSauce = new ExtraSauce(pizzaCheese);
        //When
        BigDecimal price = pizzaExtraCheeseSauce.getPrice();
        //Then
        Assertions.assertEquals(0, price.compareTo(BigDecimal.valueOf(40)));
    }

    @Test
    void shouldCalculateWeightGivenManyDecorators() {
        //Given
        MenuItem pizzaItem = new Dish("pizza", BigDecimal.valueOf(32), true, 400);
        MenuItem pizzaCheese = new ExtraCheese(pizzaItem);
        MenuItem pizzaExtraCheeseSauce = new ExtraSauce(pizzaCheese);
        //When
        int pizzaExtraCheeseSauceWeight = pizzaExtraCheeseSauce.getWeight();
        //Then
        Assertions.assertEquals(480, pizzaExtraCheeseSauceWeight);
    }

    @Test
    void shouldNotModifyOriginalMenuItem() {
        //Given
        MenuItem pizzaItem = new Dish("pizza", BigDecimal.valueOf(32), true, 400);
        MenuItem pizzaCheese = new ExtraCheese(pizzaItem);
        MenuItem pizzaExtraCheeseSauce = new ExtraSauce(pizzaCheese);
        //When
        pizzaExtraCheeseSauce.getPrice();
        pizzaExtraCheeseSauce.getWeight();
        pizzaExtraCheeseSauce.getDescription();
        BigDecimal price = pizzaItem.getPrice();
        int weight = pizzaItem.getWeight();
        String description = pizzaItem.getDescription();
        //Then
        Assertions.assertEquals(0, price.compareTo(BigDecimal.valueOf(32)));
        Assertions.assertEquals(400, weight);
        Assertions.assertEquals("pizza", description);
    }

}