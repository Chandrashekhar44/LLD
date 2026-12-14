package Tomato.models;

import java.util.ArrayList;
import java.util.List; 
public class Restaurent{
   private static int nextRestaurentId = 0;
   private int restaurentId;
   private  String name;
   private String location;
   private List<MenuItem> menu = new ArrayList<>();

   public Restaurent(String name,String location){
    this.name = name;
    this.location = location;
    this.restaurentId = nextRestaurentId++;
   }

   public String getName(){
    return name;
   }

   public void setName(String newName){
      name = newName;

   }

   public String getLocation(){
    return location;

   }

   public void setLocation(String newLocation){
       location = newLocation; 
   }

   public void addMenuItem(MenuItem item){
    menu.add(item);
   }

   public List<MenuItem> getMenu(){
    return menu;
   }

}