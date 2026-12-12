package com.mike.foodflow.discount;

import com.mike.foodflow.model.Order;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.*;

class HappyHoursDiscountTest {

//    @Test
//    void shouldApplyTwentyPercentDiscountDuringHappyHours(){
//        //Arrange
//        Clock clock = Clock.fixed(
//                Instant.parse("2026-12-07T16:00:00Z"),
//                ZoneId.of("UTC")
//        );
//        Order order = new Order(BigDecimal.valueOf(100));
//        DiscountPolicy policy = new HappyHoursDiscount(BigDecimal.valueOf(0.2), clock);
//        //Act
//        BigDecimal discountedPrice = policy.apply(order);
//        //Assert
//        Assertions.assertEquals(0, discountedPrice.compareTo(BigDecimal.valueOf(80)));
//        assertTrue(discountedPrice.compareTo(BigDecimal.valueOf(80))==0);
//    }


}