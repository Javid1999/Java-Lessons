package DesignPatternLab.Task1;
import DesignPatternLab.Task1.*;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer(
                "Javid",
                27,
                12,
                false,
                false,
                2000,
                15000,
                450
        );

        CreditApplicationService service = new CreditApplicationService();

        service.addCreditCheck(new SanctionCheck());

        service.addCreditCheck(new AgeCheck());
        service.addCreditCheck(new WorkExperienceCheck());
        service.addCreditCheck(new BlackListCheck());
        service.addCreditCheck(new SalaryCheck());
        service.addCreditCheck(new CreditScoreCheck());

        boolean result = service.processApplication(customer);
        System.out.println(result);

        System.out.println(result ? "Credit APPROVED" : "Credit REJECTED");

    }
}
