/******************************************************************************

Proxy structural design pattern

Surrogates / act as placeholder for another object to control it (logging, lazy loading, security, expensize object creation, Connection, Permission check )

Subject, SubjectProxy, RealSubject

ex: Lazy loading debit card infomation
    GateWay, GateWayProxy, RealGateway
    
*******************************************************************************/
import java.util.*;

interface Gateway {
    public void pay(double amount);
}
class RealGateway implements Gateway {
    private String debitCardNumber;
    public RealGateway() {
        Scanner s = new Scanner(System.in);
		System.out.println("Enter Debit card number");
        debitCardNumber = s.nextLine();
        s.close();
    }
    public void pay(double amount) {
        System.out.format("Making payment from Debit card %s for amount %.2f\n", debitCardNumber, amount);
    }
}
class GateWayProxy implements Gateway {
    private RealGateway realGateway;
    public void pay(double amount) {
        if( realGateway == null) {
            realGateway = new RealGateway();
        }
        realGateway.pay(amount);
    }
}
public class Main
{
	public static void main(String[] args) {
		GateWayProxy gateWayProxy = new GateWayProxy();
		gateWayProxy.pay(200.00);
		gateWayProxy.pay(399.03);
	}
}
