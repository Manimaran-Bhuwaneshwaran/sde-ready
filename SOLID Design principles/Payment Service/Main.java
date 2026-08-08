/******************************************************************************

SOLID Design Principle - Payment Service

*******************************************************************************/
import java.util.*;

public class Main
{
	public static void main(String[] args) {
	    Main main = new Main();
	    main.seedData();
	    String marchant = main.getMarchant();
	    int billAmount = main.getBillAmount();
		System.out.format(
	    "\nAssume, You orderd the good(s) / product(s) fromt %s worth %d INR.\n" +
		"Now You are about to pay.\n"+
		"Choose the payment method you wish to use.\n", marchant, billAmount);
		PaymentGateway paymentGateway = new PaymentGateway();
		System.out.println(paymentGateway.availablePaymentMethods());
		
		Scanner getter = new Scanner(System.in);
		String paymentMethodName = getter.nextLine();
		PaymentMethod userOptedPaymentMethod = paymentGateway.selectPaymentMethod(paymentMethodName);
		
		new PaymentService().makePayment(userOptedPaymentMethod, billAmount, marchant);
		
	}
	private final List<Map<String, Object>> dataStore = new ArrayList<>();
    private final Random random = new Random();
    private void seedData() {
        dataStore.add(createEntry("Amazon", 150));
        dataStore.add(createEntry("Starbucks", 5));
        dataStore.add(createEntry("Apple", 1200));
        dataStore.add(createEntry("Netflix", 15));
        dataStore.add(createEntry("Walmart", 85));
        dataStore.add(createEntry("Uber", 25));
    }

    private Map<String, Object> createEntry(String merchant, int amount) {
        Map<String, Object> entry = new HashMap<>();
        entry.put("merchant", merchant);
        entry.put("amount", amount);
        return entry;
    }
    public String getMarchant() {
        if (dataStore.isEmpty()) return "Unknown";
        
        int randomIndex = random.nextInt(dataStore.size());
        Map<String, Object> randomEntry = dataStore.get(randomIndex);
        
        return (String) randomEntry.get("merchant");
    }

    public int getBillAmount() {
        if (dataStore.isEmpty()) return 0;

        int randomIndex = random.nextInt(dataStore.size());
        Map<String, Object> randomEntry = dataStore.get(randomIndex);
        
        return (int) randomEntry.get("amount");
    }
}
