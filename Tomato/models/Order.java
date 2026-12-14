package Tomato.models;

import java.util.List;
import Tomato.strategies.PaymentStrategy;


public abstract  class Order {
    private static int otherIdNumber = 1;
    protected  int orderId ;
    protected  User user;
    protected  Restaurent restaurent;
    protected  List<MenuItem> items;
    protected  double total;
    protected String scheduled;
    protected PaymentStrategy paymentStrategy;


    public Order(){
        this.user = null;
        this.restaurent = null;
        this.paymentStrategy = null;
        this.total = 0.0;
        this.scheduled = "";
        this.orderId = otherIdNumber++;
    }

    public boolean processPayment(){
        if(paymentStrategy != null){
            paymentStrategy.pay(total);
            return true;
        }else{
            System.out.println("Choose a payment method first");
            return false;
        }
    }

    public abstract String getType();

    public int getOrderId(){
        return orderId;
    }

    public void setUser(User u){
        user = u;

    }

    public User getUser(){
        return user;
    }

    public void setRestaurent(Restaurent r){
        restaurent = r;

    }

    public Restaurent getRestaurent(){
        return restaurent;
    }

    public void setItems(List<MenuItem> its){

        items = its;
        total = 0;
        for(MenuItem i : items){
            total += i.getPrice();
        }

    }

    public List<MenuItem> getItems(){
        return items;
    }

    public void setPaymentStrategy(PaymentStrategy y){
        paymentStrategy = y;
    }

    public void setScheduled(String s){
        scheduled = s;


    }

    public String getScheduled(){
        return scheduled;
    }

    public double getTotal(){
        return total;
    }

    public void setTotal(double total){
         this.total = total;

    }



    
}
