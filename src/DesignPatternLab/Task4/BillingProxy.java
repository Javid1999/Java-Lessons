package DesignPatternLab.Task4;

public class BillingProxy implements UsageReport {
    private BillingService billingService;
    private final User user;

    public BillingProxy(User user){
        this.user = user;
    }
    @Override
    public String getReport(String phoneNumber) {

        boolean hasAccess =
              user.getRole()== UserRole.OPERATOR
                || user.getPhoneNumber().equals(phoneNumber);

        if (!hasAccess) {
            throw new SecurityException("Bu hesabati gormeye icaze yoxdur!");
        }
        if (billingService == null) {
            billingService = new BillingService();
        }
        return billingService.getReport(phoneNumber);
    }
}
