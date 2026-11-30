package DesignPatternLab.Task1;

public class SanctionCheck implements CreditCheck {

    @Override
    public boolean check(Customer customer) {
        return !customer.isSanctioned();
    }
}