package DesignPatternLab.Task2;

public class MailBoxDelivery implements DeliveryStrategy{
    @Override
    public double calculatePrice(double orderAmount) {
        if (orderAmount >= 50) {
            return 0;
        } else
            return 3;
    }

    @Override
    public String getDeliveryTime() {
        return "2 gun";
    }
}
