public class PaymentProcessor {
    
    public void execute(Party debtor, Party creditor, Double amount) {
        System.out.println("Generic execution:");
        System.out.println("Payment message prepration");
        System.out.println("Payment service provider status check");
        System.out.println();
        System.out.println("Outgoing payment message: for " + amount + " Rs.");
        System.out.println("Incoming payment feedback: for " + amount + " Rs.");
        System.out.format("Debiting %s's account %s:%s with %f Rs.\n", debtor.getName(),
        debtor.getAccountNumber(), debtor.getBranchId(), amount);
        System.out.format("Crediting %s's account %s:%s with %f Rs.\n", creditor.getName(),
        creditor.getAccountNumber(), creditor.getBranchId(), amount);
        System.out.println();
    }
}