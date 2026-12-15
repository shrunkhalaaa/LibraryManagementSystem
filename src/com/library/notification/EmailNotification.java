package com.library.notification;

import com.library.interfaces.NotificationObserver;

public class EmailNotification implements NotificationObserver {

    @Override
    public void notify(String message) {
        System.out.println("Email Notification: " + message);
    }
}
