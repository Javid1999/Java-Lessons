package DesignPatternLab.Task3.BProvider;

import DesignPatternLab.Task3.PaymentGateway;

public class ProviderBAdapter implements PaymentGateway {

    private final ExternalProviderB provider;

    public ProviderBAdapter() {
        this.provider = new ExternalProviderB();
    }

    @Override
    public boolean pay(double amountInAZN) {

        try {
            provider.executePayment(amountInAZN);
            return true;

        } catch (RuntimeException e) {
            System.out.println("Provider B error: "
                    + e.getMessage());

            return false;
        }
    }
}




