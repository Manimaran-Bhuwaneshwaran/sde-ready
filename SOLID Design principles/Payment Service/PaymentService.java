class PaymentService {
    public void makePayment(PaymentMethod paymentmethod, int amount, String creditor) {
        paymentmethod.initiatePayment(amount, creditor);
    }
}