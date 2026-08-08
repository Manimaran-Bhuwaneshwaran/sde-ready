public class RazorPay implements PaymentGateway {
    private PaymentAdapter paymentAdapter;
    public void pay(String paymentType, String creditor, Integer amount) {
        if(paymentType.equals("DD") || paymentType.equals("Cheque")) {
            paymentAdapter = new PaymentAdapter(paymentType);
            paymentAdapter.pay(paymentType,creditor, amount);
        } else if(paymentType.equals("NEFT")) {
            System.out.println("making NEFT payment via RazorPay API call to process Payment for creditor: " + creditor + " for amount: " + amount);
        } else if(paymentType.equals("IMPS")) {
            System.out.println("making IMPS payment via RazorPay API call to process Payment for creditor: " + creditor + " for amount: " + amount);
        } else {
            System.out.println("unsupported payment type: " + paymentType + ". Please contact " + this.getClass().getSimpleName() + "'s operations team");
        }
    }
}