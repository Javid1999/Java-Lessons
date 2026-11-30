package DesignPatternLab.Task2;

public class SameDayDelivery implements DeliveryStrategy{


    @Override
    public double calculatePrice(double orderAmount) {
        return 15;
    }

    @Override
    public String getDeliveryTime() {
        return "Today";
    }
}
