package DesignPatternLab.Task3;

public class PaymentService {
    public void makePayment(
            PaymentGateway gateway,
            double amountInAZN
    ) {

        boolean result = gateway.pay(amountInAZN);

        if (result) {
            System.out.println("Payment successful!");
        } else {
            System.out.println("Payment failed!");
        }
    }
}
