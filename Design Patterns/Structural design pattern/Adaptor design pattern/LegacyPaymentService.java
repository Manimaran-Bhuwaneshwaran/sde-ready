public interface LegacyPaymentService {
    public void makeDDPayment(String creditor, Integer amount);
    public void makeChequePayment(String creditor, Integer amount);
}