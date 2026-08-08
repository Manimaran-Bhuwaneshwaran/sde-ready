/******************************************************************************

Behavioural design pattern - Observer

Subject - producer - has list of observers (consumers)
Observer  - contarct
Concrete Observer - consumers

Order Management
Order
- observer: [Observer]

Observer -> DeliveryObserver
      -> OutletObserver
      -> SMSObserver
      
on new food order, delivery parterners, Restraunt outlets should be notified
then user should be notified with SMS

*******************************************************************************/
import java.util.*;

class Dish {
    public String name, customerName, customerAddress;
    public Double prize;
}
interface Watcher {
    public void act(Dish dish);
}
class DeliveryObserver implements Watcher {
    public void act(Dish dish) {
        System.out.println("DeliveryObserver got the new order");
        System.out.format("Dish name: %s, price:  %.2f \nCustomer name: %s, address: %s\n", 
        dish.name, dish.prize, dish.customerName, dish.customerAddress);
        System.out.println("I will go to outlet and wait. If dish gets ready will pickup and deliver to customer ASAP");
    }
}
class OutletObserver implements Watcher {
    public void act(Dish dish) {
        System.out.println("OutletObserver got the new order");
        System.out.format("Dish name: %s, price:  %.2f \nCustomer name: %s, address: %s\n", 
        dish.name, dish.prize, dish.customerName, dish.customerAddress);
        System.out.println("I will prepare the dish. If dish gets ready will hand over dish to delivery partner");
    }
}
class SMSObserver implements Watcher {
    public void act(Dish dish) {
        System.out.println("SMSObserver got the new order");
        System.out.format("Dish name: %s, price:  %.2f \nCustomer name: %s, address: %s\n", 
        dish.name, dish.prize, dish.customerName, dish.customerAddress);
        System.out.println("Your order success fully placed");
    }
}
class Order {
    private List<Watcher> watchers = new ArrayList<>();

    public void makeOrder(Dish dish) {
        System.out.println("Placing the order");
        for(Watcher watcher: watchers) {
            System.out.println("/U/");
            watcher.act(dish);
            System.out.println("");
        }
        System.out.println("Order placed");
    }
    
    public void addWatcher(Watcher watcher) {
        watchers.add(watcher);
    }
    
    public void removeWatcher(Watcher watcher) {
        watchers.remove(watcher);
    }
}
public class Main
{
	public static void main(String[] args) {
		Order order = new Order();
		order.addWatcher(new DeliveryObserver());
		order.addWatcher(new OutletObserver());
		order.addWatcher(new SMSObserver());
		
	    Dish dish = new Dish();
	    dish.name = "Veg meals";
	    dish.prize = 245.65;
	    dish.customerName = "Chandru";
	    dish.customerAddress = "ABC street, MN, XYZ. - 123456";
	    
		order.makeOrder(dish);
	}
}
