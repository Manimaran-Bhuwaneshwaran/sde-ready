public class DDPaymentService implements LegacyPaymentService {
    public void makeDDPayment(String creditor, Integer amount) {
        System.out.println("Processing DD Payment for creditor: " + creditor + " for amount: " + amount);
    }
    public void makeChequePayment(String creditor, Integer amount) {
        System.out.println("not supportted !");
    }
}