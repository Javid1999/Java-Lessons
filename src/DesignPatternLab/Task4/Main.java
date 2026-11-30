package DesignPatternLab.Task4;

public class Main {
    public static void main(String[] args) {
        User subscriber = new User(
                "Javid",
                "0513374509",
                UserRole.SUBSCRIBER
        );

        User operator = new User(
                "Operator",
                "*5522",
                UserRole.OPERATOR
        );
        UsageReport subscriberProxy= new BillingProxy(subscriber);

        UsageReport operatorProxy = new BillingProxy(operator);

        System.out.println("===  Subscriber Proxy ====");
        System.out.println(subscriberProxy.getReport(("0513374509")));

        System.out.println("===  Operator Proxy ====");

        System.out.println(operatorProxy.getReport(("0509944484")));
    }
}
