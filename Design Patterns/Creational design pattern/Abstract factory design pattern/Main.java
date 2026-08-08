/******************************************************************************

Abstract factory (creational design pattern)

Client / Main -> Application 

                    // Abstract factory - concrete factories
                    -> GUI factory -> WinGUIFactory
                                   -> MacGUIFactory
                                   
                                            // Products - concreate products
                                            -> WinButton -> Button
                                            -> WinCheckBox -> CheckBox
                                            -> MacButton ->Button
                                            -> MacCheckBox -> CheckBox

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		Application application = new Application("windows");
		application.renderElements();
		System.out.println();
		
		application = new Application("macOS");
		application.renderElements();
		System.out.println();
		
		application = new Application("linux");
		application.renderElements();
	}
}
