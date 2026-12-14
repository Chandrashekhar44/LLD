package Tomato.factories;

import java.util.List;

import Tomato.models.*;
import Tomato.strategies.PaymentStrategy;


public interface OrderFactory {

    Order createOrder(User user,Cart cart, Restaurent restaurent, List<MenuItem> menuItem,PaymentStrategy paymentStrategy,double getTotalCost,String orderType);

    
} 