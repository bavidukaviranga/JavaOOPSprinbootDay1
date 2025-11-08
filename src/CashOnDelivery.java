public class CashOnDelivery extends Payment {
    public String deliveryAddress;

    public CashOnDelivery(double amount,String currency, String status, String deliveryAddress ){
        super(amount,currency,status);
        this.deliveryAddress=deliveryAddress;

    }

    @Override
    public void processPayment() {
        super.processPayment();
        System.out.println("Cash will be collected at delivery address: "+deliveryAddress);
        markAsCompleted(status);

    }
}
