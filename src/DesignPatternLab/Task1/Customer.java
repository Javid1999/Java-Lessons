package DesignPatternLab.Task1;

public class Customer {
    private String name;
    private int age;
    private int workExperienceMonths;
    private boolean blacklisted;
    private boolean sanctioned;
    private double salary;
    private double loanAmount;
    private int creditScore;

    public Customer(String name, int age,
                    int workExperienceMonths,
                    boolean blacklisted,
                    boolean sanctioned,
                    double salary,
                    double loanAmount,
                    int creditScore) {

        this.name = name;
        this.age = age;
        this.workExperienceMonths = workExperienceMonths;
        this.blacklisted = blacklisted;
        this.sanctioned = sanctioned;
        this.salary = salary;
        this.loanAmount = loanAmount;
        this.creditScore = creditScore;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getWorkExperienceMonths() {
        return workExperienceMonths;
    }

    public boolean isBlacklisted() {
        return blacklisted;
    }

    public boolean isSanctioned() {
        return sanctioned;
    }

    public double getSalary() {
        return salary;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public int getCreditScore() {
        return creditScore;
    }
}