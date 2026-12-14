package Tomato.factories;

import java.util.List;

import Tomato.models.*;
import Tomato.strategies.PaymentStrategy;
import Tomato.utils.TimeUtils;

public class NowOrderFactory implements OrderFactory{

    @Override
    public Order createOrder(User user,Cart cart, Restaurent restaurent, List<MenuItem> menuItem,PaymentStrategy paymentStrategy,double getTotalCost,String orderType){

        Order order = null;

        if(orderType.equals("Delivery")){
            DeliveryOrder deliveryOder = new DeliveryOrder();
            deliveryOder.setUserAddress(user.getAddress());
            order = deliveryOder;
        }else{
            PickupOrder pickupOrder = new PickupOrder();
            pickupOrder.setRestaurentAddress(restaurent.getLocation());
            order = pickupOrder;
        }

        order.setUser(user);
        order.setRestaurent(restaurent);
        order.setItems(menuItem);
        order.setPaymentStrategy(paymentStrategy);
        order.setTotal(getTotalCost);
        order.setScheduled(TimeUtils.getCurrentTime());
        return order;


    }




    
}
