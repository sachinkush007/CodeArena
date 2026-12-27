package designPattern.strategy;

public class PaymentStrategy {
    Payment payment;
    PaymentStrategy(Payment payment){
        this.payment=payment;
    }
    void makePayment() {
        payment.pay();
    }
    static void main() {
        PaymentStrategy paymentStrategy=new PaymentStrategy(new GooglePay());
        paymentStrategy.makePayment();

    }
}
