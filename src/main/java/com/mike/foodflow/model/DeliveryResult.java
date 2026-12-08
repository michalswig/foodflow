package com.mike.foodflow.model;

import java.math.BigDecimal;

public record DeliveryResult(BigDecimal deliveryCost, int estimatedMinutes) {

}
