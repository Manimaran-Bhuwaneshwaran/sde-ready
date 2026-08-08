public class PaymentPreProcessor {
    
    public void execute(Party debtor, Party creditor, Double amount) {
        System.out.println("Generic validation:");
        System.out.println("Structual validation (including mandatory fields)");
        System.out.println("Duplicate check");
        System.out.println();
        System.out.println("Debtor validation:");
        System.out.println(debtor);
        System.out.println("Account status check");
        System.out.println("Account balance check");
        System.out.println();
        System.out.println("Creditor validation:");
        System.out.println(creditor);
        System.out.println("Branch availibility check");
        System.out.println("Sanctions check check");
        System.out.format("Reserving debtor %s's account %s:%s with %f Rs.\n", debtor.getName(),
        debtor.getAccountNumber(), debtor.getBranchId(), amount);
        System.out.println();
    }
}