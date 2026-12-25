package com.mike.foodflow.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

class ComboSetTest {

    @Test
    void shouldReturnValidPriceOfGivenComboSet() {
        //Given
        MenuItem cola = new Drink("cola", BigDecimal.valueOf(10), 330, 25);
        MenuItem chicken = new Dish("chicken", BigDecimal.valueOf(25), false, 400);
        MenuItem combo = new ComboSet(List.of(cola, chicken));
        //When
        BigDecimal price = combo.getPrice();
        //Then
        Assertions.assertEquals(0, BigDecimal.valueOf(29.75).compareTo(price));
    }

    @Test
    void shouldReturnValidPriceOfGivenNestedComboSet() {
        //Given
        MenuItem cola = new Drink("cola", BigDecimal.valueOf(10), 330, 25);
        MenuItem chicken = new Dish("chicken", BigDecimal.valueOf(25), false, 400);
        MenuItem hamburger = new Dish("hamburger", BigDecimal.valueOf(40), false, 350);
        MenuItem combo = new ComboSet(List.of(cola, chicken));
        MenuItem nestedCombo = new ComboSet(List.of(combo, hamburger));
        //When
        BigDecimal nestedComboPrice = nestedCombo.getPrice();
        //Then
        Assertions.assertEquals(0, BigDecimal.valueOf(59.2875).compareTo(nestedComboPrice));
    }

    @Test
    void shouldReturnValidWeightOfGivenNestedComboSet() {
        //Given
        MenuItem cola = new Drink("cola", BigDecimal.valueOf(10), 330, 25);
        MenuItem chicken = new Dish("chicken", BigDecimal.valueOf(25), false, 400);
        MenuItem hamburger = new Dish("hamburger", BigDecimal.valueOf(40), false, 350);
        MenuItem combo = new ComboSet(List.of(cola, chicken));
        MenuItem nestedCombo = new ComboSet(List.of(combo, hamburger));
        //When
        int nestedComboWeight = nestedCombo.getWeight();
        //Then
        Assertions.assertEquals(775, nestedComboWeight);
    }

}