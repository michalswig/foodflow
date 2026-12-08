package com.mike.foodflow.service;

import com.mike.foodflow.delivery.DeliveryMethod;
import com.mike.foodflow.model.DeliveryResult;
import com.mike.foodflow.model.Order;

public class DeliveryService {

    public DeliveryResult processDelivery(DeliveryMethod method, Order order){
        return new DeliveryResult(  method.getCost(order), method.getEstimatedMinutes());
    }

}
