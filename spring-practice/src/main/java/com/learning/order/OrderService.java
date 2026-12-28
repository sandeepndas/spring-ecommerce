
package com.learning.order;

import com.learning.notification.EmailNotificationService;

public class OrderService {

    private final EmailNotificationService notificationService =
            new EmailNotificationService();

    public void placeOrder(String productName) {

        System.out.println("Order placed for: " + productName);

        notificationService.sendNotification(
                "Your order for " + productName + " is confirmed."
        );
    }
}
