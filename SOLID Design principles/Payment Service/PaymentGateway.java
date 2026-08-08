import java.util.*;

class PaymentGateway {
    private Map<String, PaymentMethod> paymentMethods;
    
    public PaymentGateway() {
        this.paymentMethods = new HashMap<>();
        this.paymentMethods.put("UPI", new UPI());
        this.paymentMethods.put("Agent", new Agent());
    }
    public Set<String> availablePaymentMethods() {
        return this.paymentMethods.keySet();
    }
    public PaymentMethod selectPaymentMethod(String paymentMethodName) {
        return this.paymentMethods.getOrDefault(paymentMethodName, 
        (amount, creditor)-> {
            System.err.format("\nUnable to pay %d to %s. Because, Payment Method %s does not exists",
            amount, creditor, paymentMethodName);
            
        });
    }
}