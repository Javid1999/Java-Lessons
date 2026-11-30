package DesignPatternLab.Task1;

public class CreditScoreCheck implements CreditCheck{
    @Override
    public boolean check(Customer customer) {
        return customer.getCreditScore()>=600;
    }
}
