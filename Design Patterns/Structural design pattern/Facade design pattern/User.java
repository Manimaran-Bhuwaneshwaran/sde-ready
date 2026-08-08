/******************************************************************************

Facade design pattern

Client -> Facade-> SubSystem(s)

User -> InstantPayment -> PaymentPreProcessor
                       -> PaymentProcesser
                       -> PaymentPostProcessor

*******************************************************************************/
import java.util.HashMap;
import java.util.Map;

public class User
{
	public static void main(String[] args) {
        System.out.println("==================\nStart: Instant Payments\n==================");
	    InstantPayment instantPayment= new InstantPayment();
	    instantPayment.execute(getDebtor(), getCreditor(), 33000.00);
        System.out.println("==================\nEnd: Instant Payments\n==================");
	}
	
	public static Party getDebtor() {
        Map<String, String> debtorMisc = new HashMap<>();
        debtorMisc.put("country", "United Kingdom");
        debtorMisc.put("currency", "GBP");
        debtorMisc.put("contact", "Emily Brown");

        return new Party(
                "Brown Industries Ltd.",  // name
                "DEBTOR",                  // type
                "GB29NWBK60161331926819", // accountNumber (IBAN example)
                "BR-075",                  // branchId
                debtorMisc                // misc map
        );
	}
	
	public static Party getCreditor() {
	    Map<String, String> creditorMisc = new HashMap<>();
        creditorMisc.put("country", "Germany");
        creditorMisc.put("currency", "EUR");
        creditorMisc.put("contact", "Hans Müller");

        return new Party(
                "Müller Supplies GmbH",   // name
                "CREDITOR",                // type
                "DE12345678901234567890", // accountNumber (IBAN example)
                "BR-001",                  // branchId
                creditorMisc              // misc map
        );
	}
}
