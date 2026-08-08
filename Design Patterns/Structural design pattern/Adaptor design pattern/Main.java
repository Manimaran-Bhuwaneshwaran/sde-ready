/******************************************************************************

Adaptor design pattern

why Adaptor? - to bridge lagacy features with client requirements(target)

case:
Assume lagacy payment service support only DD and Cheque for credit operations
client looking for payment gateway which supports NEFT, IMPS, DD and Cheque payments

solution:
PaymentGateway(Target)
Razorpay(Concrete Target)
PayU(Concrete Target)

PaymentAdaptor(Adaptor)

LegacyPaymentService(Adaptee)
DDPaymentService(Concrete Adaptee)
ChequePaymentService(Concrete Adaptee)


*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		PaymentGateway paymentGateway = new RazorPay();
		paymentGateway.pay("DD", "Anbu", 20000);
		paymentGateway.pay("Cheque", "Guna", 25000);
		paymentGateway.pay("NEFT", "Senthil", 40000);
		paymentGateway.pay("IMPS", "Palani", 30000);
		paymentGateway.pay("UPI", "Manimaran", 100000);
		System.out.println();
		
		paymentGateway = new PayU();
		paymentGateway.pay("DD", "Mari", 20000);
		paymentGateway.pay("Cheque", "Velu", 25000);
		paymentGateway.pay("NEFT", "Rayan", 40000);
		paymentGateway.pay("IMPS", "Suba", 30000);
		paymentGateway.pay("UPI", "Manimaran", 100000);
		System.out.println();
	}
}
