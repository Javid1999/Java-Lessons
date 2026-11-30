package DesignPatternLab.Task1;

public class WorkExperienceCheck implements CreditCheck{
    @Override
    public boolean check(Customer customer) {
        return customer.getWorkExperienceMonths()>=6;
    }
}
