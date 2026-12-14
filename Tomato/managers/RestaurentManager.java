package Tomato.managers;

import java.util.ArrayList;
import java.util.List;

import Tomato.models.Restaurent;

public class RestaurentManager {
     private List<Restaurent> restaurants = new ArrayList<>();
    private static RestaurentManager instance = null;

    private RestaurentManager(){

    }

    public static RestaurentManager getInstance() {
        if (instance == null) {
            instance = new RestaurentManager();
        }
        return instance;
    }

     public void addRestaurant(Restaurent r) {
        restaurants.add(r);
    }


    
}
