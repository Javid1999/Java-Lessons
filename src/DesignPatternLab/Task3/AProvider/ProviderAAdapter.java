package DesignPatternLab.Task3.AProvider;

import DesignPatternLab.Task3.PaymentGateway;

public class ProviderAAdapter implements PaymentGateway {
    private ExternalProviderA provider;

    public ProviderAAdapter() {
        this.provider = new ExternalProviderA();
    }

    @Override
    public boolean pay(double amountInAZN) {

        long amountInKopeks = Math.round(amountInAZN * 100);

        int result = provider.makePayment(amountInKopeks);

        return result == 0;
    }
}
