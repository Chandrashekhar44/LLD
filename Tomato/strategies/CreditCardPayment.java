package Tomato.strategies;

public class CreditCardPayment implements PaymentStrategy{

    private String CardNumber;
    public CreditCardPayment(String card){
        this.CardNumber = card;
    }

    @Override
    public void pay(double amount){
        System.out.println("Amount paid" + amount + "using Credit card" + CardNumber);

    }
    
}
