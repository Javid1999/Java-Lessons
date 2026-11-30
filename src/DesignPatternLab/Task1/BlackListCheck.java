package DesignPatternLab.Task1;

public class BlackListCheck implements CreditCheck{
    @Override
    public boolean check(Customer customer) {
        return !customer.isBlacklisted();
    }
}

