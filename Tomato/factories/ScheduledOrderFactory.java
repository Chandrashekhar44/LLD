package Tomato.factories;

import java.util.List;

import java.util.List;

import Tomato.models.*;
import Tomato.utils.TimeUtils;
import Tomato.strategies.PaymentStrategy;;

public class ScheduledOrderFactory implements OrderFactory {

    private String scheduleTime;

    public ScheduledOrderFactory(String scheduleTime){
        this.scheduleTime = scheduleTime;

    }

    @Override
    public Order createOrder(User user,Cart cart, Restaurent restaurent, List<MenuItem> menuItem,PaymentStrategy paymentStrategy,double getTotalCost,String orderType){
        Order order = null;

        if (orderType.equals("Delivery")) {
            DeliveryOrder deliveryOrder = new DeliveryOrder();
            deliveryOrder.setUserAddress(user.getAddress());
            order = deliveryOrder;
        } else {
            PickupOrder pickupOrder = new PickupOrder();
            pickupOrder.setRestaurentAddress(restaurent.getLocation());
            order = pickupOrder;
        }

        order.setUser(user);
        order.setRestaurent(restaurent);
        order.setItems(menuItem);
        order.setPaymentStrategy(paymentStrategy);
        order.setScheduled(scheduleTime);
        order.setTotal(getTotalCost);
        return order;

    }


    
}
