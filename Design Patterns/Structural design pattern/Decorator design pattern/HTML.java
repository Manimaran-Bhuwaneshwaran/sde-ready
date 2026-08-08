/******************************************************************************

Decorator design pattern - structural design pattern

Client -> Component -> Concrete Component
          -> Decorator -> Concrete Decorator
         
Here, Decorator has dependency with Component and has Component type and return Component.

Example:

HTML -> Element -> UnaryElement
                -> ElementDecorator -> FlexDecorator, PaddingDecorator, MarginDecorator ...
        Here, each Decorator will receive element instance and speific propertyValue then mutate it then return the mutated instance
        
*******************************************************************************/

public class HTML
{
	public static void main(String[] args) {
	    System.out.println("Simple paragraph element");
		Element element = new UnaryElement("p","email","email","Sample text");
		element.render();
		System.out.println("======================\n");
		
	    System.out.println("Bolded paragraph element");
		Element boldElement = new BoldDecorator(element);
		boldElement.render();
		System.out.println("======================\n");
		
	    System.out.println("Bolded + Padded paragraph element");
		Element paddedFlexedElement = new PaddingDecorator(boldElement, "20px"); // padding 20px
		paddedFlexedElement.render();
		System.out.println("======================\n");
		
	    System.out.println("Bolded + Padded + Margined paragraph element");
		Element marginedAndPaddedFlexedElement = new MarginDecorator(paddedFlexedElement, "20px"); // margin 20px
		marginedAndPaddedFlexedElement.render();
		System.out.println("======================\n");
		
	}
}
