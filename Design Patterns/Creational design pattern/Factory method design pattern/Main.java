/******************************************************************************

Factory (creational design pattern) method design pattern
----------------------------------------------------------
App(Client) -> Factory -> ConcreteCreator -> Creator 
                       -> ConcreteProduct -> Product
----------------------------------------------------------
Main / Restaurant -> Chef -> Cook
                   
                   -> Parota -> Dish
                   -> Briyani -> Dish
----------------------------------------------------------

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		Chef myChef = new Chef();
		
		myChef.makeDish("parota");
		System.out.println();
		
		myChef.makeDish("briyani");
		System.out.println();
		
		myChef.makeDish("dosa");
		System.out.println();
	}
}
