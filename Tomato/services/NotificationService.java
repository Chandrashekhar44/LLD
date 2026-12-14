package Tomato.services;

import Tomato.models.Order;

public class NotificationService {

    public static void notify(Order order){
        System.out.println("Notification: New " + order.getType() + " order placed! | Order ID: " + order.getOrderId() + " | Customer: " + order.getUser().getName() + " | Restaurant: " + order.getRestaurent().getName() + " | Total: ₹" + order.getTotal() + " | Payment: Done");
    }


    
}
