/******************************************************************************

Strategy design pattern

Strategy
        -> ConcreteStrategy
    -> Context 
    -> App
PaymentMethod
        -> DebitPay
        -> CreditPay
        -> UPIPay
    -> PaymentGateway
    -> App
*******************************************************************************/
interface PaymentMethod {
    public void pay();
}
class DebitPay implements PaymentMethod {
    public void pay() {
        System.out.println("paying via Debit card");
    }
}
class CreditPay implements PaymentMethod {
    public void pay() {
        System.out.println("paying via Credit card");
    }
}
class UPIPay implements PaymentMethod {
    public void pay() {
        System.out.println("paying via UPI");
    }
}
class PaymentGateway {
    PaymentMethod payMethod = new UPIPay();
    public void changePaymentMethod(PaymentMethod targetPayMethod) {
        payMethod = targetPayMethod;
    }
    public void makePayment() {
        payMethod.pay();
    }
}
public class Main
{
	public static void main(String[] args) {
		PaymentGateway paymentGateway = new PaymentGateway();
		
		paymentGateway.changePaymentMethod(new DebitPay());
		paymentGateway.makePayment();
		
		paymentGateway.changePaymentMethod(new CreditPay());
		paymentGateway.makePayment();
		
		paymentGateway.changePaymentMethod(new UPIPay());
		paymentGateway.makePayment();
	}
}