package DesignPatternLab.Task4;

public class BillingService implements UsageReport {



    public BillingService() {
        System.out.println("BillingService created");

        try{
            Thread.sleep(2000);
        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
            throw  new  RuntimeException();
        }
        System.out.println("Billing Service started");


        }

    @Override
    public String getReport(String phoneNumber) {
        System.out.println("Billing Service started" + phoneNumber);
        return "Internet: 10 GB | Minutes: 200 | SMS: 50";



    }
}
