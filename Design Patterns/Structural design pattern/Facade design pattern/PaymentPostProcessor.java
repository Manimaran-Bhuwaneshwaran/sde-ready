public class PaymentPostProcessor {
    
    public void execute(Party debtor, Party creditor, Double amount) {
        System.out.println("Generic notification:");
        System.out.println("Ledger update");
        System.out.println("Database update for txn amount: "+ amount + " Rs.");
        System.out.println();
        System.out.println("Debtor notification: (Debit sucsess)");
        System.out.println(debtor);
        System.out.println("Email");
        System.out.println("SMS");
        System.out.println("push notification");
        System.out.println();
        System.out.println("Creditor notification: (Credit sucsess)");
        System.out.println(debtor);
        System.out.println("Email");
        System.out.println("SMS");
        System.out.println("push notification");
        System.out.println();
    }
}