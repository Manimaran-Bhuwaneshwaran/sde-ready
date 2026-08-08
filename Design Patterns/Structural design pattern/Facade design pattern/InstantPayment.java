public class InstantPayment {
    
    private PaymentPreProcessor paymentPreProcessor;
    private PaymentProcessor paymentProcessor;
    private PaymentPostProcessor paymentPostProcessor;
    
    public InstantPayment() {
        this.paymentPreProcessor = new PaymentPreProcessor(); 
        this.paymentProcessor = new PaymentProcessor();
        this.paymentPostProcessor = new PaymentPostProcessor();   
    }
    
    public void execute(Party debtor, Party creditor, Double amount) {
        System.out.println("==================\nPre processing\n==================");
        this.paymentPreProcessor.execute(debtor, creditor, amount);
        System.out.println("\n\n\n==================\nProcessing\n==================");
        this.paymentProcessor.execute(debtor, creditor, amount);
        System.out.println("\n\n\n==================\nPost processing\n==================");
        this.paymentPostProcessor.execute(debtor, creditor, amount);
    }
}