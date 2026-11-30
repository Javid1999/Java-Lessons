package DesignPatternLab.Task2;

public class Main {
    public static void main(String[] args) {
        DeliveryService deliveryService = new DeliveryService();

        DeliveryStrategy strategy= deliveryService.getStrategy("MAILBOX");

        System.out.println("Xidmet haqqi: "+strategy.calculatePrice(45));
        System.out.println("Chatdirilma gunu: " +strategy.getDeliveryTime());
    }
}
