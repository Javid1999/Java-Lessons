package DesignPatternLab.Task3.BProvider;

public class ExternalProviderB {

    public void executePayment(double amountInAZN) {

        System.out.println("Provider B: " +amountInAZN + " AZN");

        if(amountInAZN < 0) {
            throw new IllegalArgumentException("Invalid payment amount");
        }
    }
}
