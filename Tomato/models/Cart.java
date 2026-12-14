package Tomato.models;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private Restaurent restaurent;
    private List<MenuItem> items = new ArrayList<>();

    public Cart(){
        restaurent = null;
    }

    public double getTotalCost(){
        double sum = 0;
        for(MenuItem its : items){
            sum += its.getPrice();
        }

        return sum;
    }

    public void addItem(MenuItem item){
        if(restaurent == null){
            System.out.println("Cart : Set a restaurent before adding items");
            return ;
        }

        items.add(item);
    }

    public boolean isEmpty(){
        return restaurent == null || items.isEmpty();
    }

    public void clear(){
        items.clear();
        restaurent = null;
    }

    public List<MenuItem> getItems(){
        return items;
    }

    public void setRestaurent(Restaurent n){
        restaurent = n;

    }

    public Restaurent getRestaurent(){
        return restaurent;

    }


    
}
