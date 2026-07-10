package com.nour.fooddelivery.model;
// list of fixed constant values orderStatus.statuses are accessed through enum to prevent bad data
public enum OrderStatus {

    PLACED,
    PREPARING,
    OUT_FOR_DELIVERY,
    DELIVERED,
    CANCELLED

}
