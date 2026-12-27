package designPattern.strategy;

public class GooglePay implements Payment{
    @Override
    public void pay() {
        System.out.println("Payment using Google Pay");
    }
}
