
package com.learning;

import com.learning.order.OrderService;

public class Main {

    public static void main(String[] args) {

        OrderService orderService = new OrderService();

        orderService.placeOrder("MacBook Pro");
    }
}
