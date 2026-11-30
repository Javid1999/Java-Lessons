package DesignPatternLab.Task3.AProvider;

public class ExternalProviderA {
    public int makePayment(long amountInKopeks) {
        System.out.println("Provider A: " +  amountInKopeks + " qəpik");
        return 0;
    }
}
