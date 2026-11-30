package DesignPatternLab.Task2;

public interface DeliveryStrategy {
    double calculatePrice(double orderAmount);

    String getDeliveryTime();

}
