package DesignPatternLab.Task2;

public class DeliveryService {
    public DeliveryStrategy getStrategy(String deliveryType){

        switch (deliveryType.toUpperCase()){
            case "MAILBOX" :
                return new MailBoxDelivery();
            case "SAME_DAY" :
                return new SameDayDelivery();
            default:
                throw new IllegalArgumentException("Invalid deliveryType: " + deliveryType);

        }
    }
}
