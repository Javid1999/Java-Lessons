package DesignPatternLab.Task1;

public class AgeCheck implements CreditCheck{
    @Override
    public boolean check(Customer customer) {
        return customer.getAge() >= 18 && customer.getAge() <= 65;
    }
}
