package com.canteen.service.factory;

import com.canteen.dto.NotificationRequest;
import com.canteen.entity.CanteenOrder;
import com.canteen.entity.User;
import com.canteen.entity.enums.NotificationChannel;

public final class NotificationFactory {

    private NotificationFactory() {
    }

    public static NotificationRequest orderConfirmation(User user, CanteenOrder order) {
        NotificationRequest request = new NotificationRequest();
        request.setUserId(user.getId());
        request.setChannel(NotificationChannel.EMAIL);
        request.setSubject("Order Confirmation #" + order.getId());
        request.setMessage("Thanks " + user.getFirstName() + ", your order #" + order.getId()
                + " has been received. Estimated ready at: " + order.getEstimatedReadyAt());
        return request;
    }

    public static NotificationRequest orderReady(User user, CanteenOrder order) {
        NotificationRequest request = new NotificationRequest();
        request.setUserId(user.getId());
        request.setChannel(NotificationChannel.EMAIL);
        request.setSubject("Order Ready #" + order.getId());
        request.setMessage("Hi " + user.getFirstName() + ", your order #" + order.getId() + " is ready for pickup.");
        return request;
    }
}
