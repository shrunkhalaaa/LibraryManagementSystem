package com.library.factory;

import com.library.interfaces.NotificationObserver;
import com.library.notification.EmailNotification;

public class NotificationFactory {

    public static NotificationObserver createNotification(String type) {

        if (type.equalsIgnoreCase("EMAIL")) {
            return new EmailNotification();
        }

        throw new IllegalArgumentException(
                "Unknown notification type: " + type
        );
    }
}

