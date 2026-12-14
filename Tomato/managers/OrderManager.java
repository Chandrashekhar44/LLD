package Tomato.managers;

import java.util.ArrayList;
import java.util.List;

import Tomato.models.Order;

public class OrderManager {
    private List<Order> orders= new ArrayList<>();
    private static OrderManager instance = null;

    public OrderManager(){

    }

    public static OrderManager getInstance(){
        if(instance == null){
            instance = new OrderManager();
        }

        return instance;
    }

    public void addOrder(Order order) {
        orders.add(order);
    }
    
}
