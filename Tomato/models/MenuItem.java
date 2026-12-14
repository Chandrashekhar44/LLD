package Tomato.models;

public class MenuItem {

    private String code;
    private String name;
    private int price;

    public MenuItem(String code,String name , int price){
        this.code = code;
        this.name = name;
        this.price = price;

    }

    public void setCode(String c){
        code = c;

    }

    public String getCode(){
        return code;
    }
    public void setName(String n){
        name = n;

    }

    public String getName(){
        return name;
    }
    public void setPrice(int p){
        price = p;

    }

    public int getPrice(){
        return price;
    }

    
    
}
