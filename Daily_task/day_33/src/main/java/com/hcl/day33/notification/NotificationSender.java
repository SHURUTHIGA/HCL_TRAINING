package com.hcl.day33.notification;

public interface NotificationSender {
    void sendOrderConfirmation(String customerEmail, Long orderId);
}
