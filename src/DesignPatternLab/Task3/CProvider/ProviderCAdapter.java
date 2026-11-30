package DesignPatternLab.Task3.CProvider;

import DesignPatternLab.Task3.PaymentGateway;

public class ProviderCAdapter implements PaymentGateway {

    private final ExternalProviderC provider;

    public ProviderCAdapter() {
        this.provider = new ExternalProviderC();
    }

    @Override
    public boolean pay(double amountInAZN) {

        // AZN -> USD
        double amountInUSD = amountInAZN / 1.70;

        try {
            provider.processPayment(amountInUSD);
            return true;

        } catch (RuntimeException e) {
            System.out.println("Provider C error: "
                    + e.getMessage());

            return false;
        }
    }
}