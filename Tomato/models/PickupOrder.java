package Tomato.models;
public class PickupOrder extends Order {
    private String restaurentAddress;

    public PickupOrder(){
        restaurentAddress = "";
    }

     

    @Override
    public String getType(){
        return "PickUp";

    }

    public void setRestaurentAddress(String a){
        restaurentAddress = a;

    }

    public String getRestaurentAddress(){
        return restaurentAddress;
    }

    
}
