public interface PaymentGateway {
    public void pay(String paymentType, String creditor, Integer amount);
}