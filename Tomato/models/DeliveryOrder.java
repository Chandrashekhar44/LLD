package Tomato.models;

public class DeliveryOrder extends  Order{

    private String userAddress;

    public DeliveryOrder(){
        userAddress = null;

    }

    @Override
    public String getType(){
        return "Deliver";
    }

    public void setUserAddress(String s){
        userAddress = s;

    }

    public  String getUserAddress(){

        return userAddress;

    }
    
}
