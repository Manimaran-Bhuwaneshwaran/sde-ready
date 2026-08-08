public class ChequePaymentService implements LegacyPaymentService {
    public void makeDDPayment(String creditor, Integer amount) {
        System.out.println("not supportted !");
    }
    public void makeChequePayment(String creditor, Integer amount) {
        System.out.println("Processing Cheque Payment for creditor: " + creditor + " for amount: " + amount);
    }
}