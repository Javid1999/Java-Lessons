package DesignPatternLab.Task1;

public class SalaryCheck implements CreditCheck{
    @Override
    public boolean check(Customer customer) {
        return customer.getLoanAmount()<= customer.getSalary()*10;
    }
}
