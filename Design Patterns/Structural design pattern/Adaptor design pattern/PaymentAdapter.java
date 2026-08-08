public class PaymentAdapter implements PaymentGateway {
    private LegacyPaymentService legacyPaymentService;
    public PaymentAdapter(String paymentType) {
        if(paymentType.equals("DD")) {
            legacyPaymentService = new DDPaymentService();
        } else if(paymentType.equals("Cheque")) {
            legacyPaymentService = new ChequePaymentService();
        }
    }
    public void pay(String paymentType, String creditor, Integer amount) {
        if(paymentType.equals("DD")) {
            legacyPaymentService.makeDDPayment(creditor, amount);
        } else if(paymentType.equals("Cheque")) {
            legacyPaymentService.makeChequePayment(creditor, amount);
        }
    }
}