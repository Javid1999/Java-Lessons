package DesignPatternLab.Task3;

import DesignPatternLab.Task3.AProvider.ProviderAAdapter;
import DesignPatternLab.Task3.BProvider.ProviderBAdapter;
import DesignPatternLab.Task3.CProvider.ProviderCAdapter;

public class Main {
    public static void main(String[] args) {

        PaymentService paymentService =
                new PaymentService();

        PaymentGateway providerA =
                new ProviderAAdapter();

        PaymentGateway providerB =
                new ProviderBAdapter();

        PaymentGateway providerC =
                new ProviderCAdapter();

        System.out.println("=== Provider A ===");
        paymentService.makePayment(providerA, 100);

        System.out.println("\n=== Provider B ===");
        paymentService.makePayment(providerB, 200);

        System.out.println("\n=== Provider C ===");
        paymentService.makePayment(providerC, 100);
    }
}

