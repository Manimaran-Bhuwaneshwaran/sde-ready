public class Application {
    private GUIFactory factory;
    public Application(String os) {
        if(os.equals("windows")) {
            factory = new WinGUIFactory();
        } else if (os.equals("macOS")) {
            factory = new MacGUIFactory();
        } else {
            throw new IllegalStateException("GUI elements not availbale for selected os " + os);
        }
    }
    public void renderElements() {
        factory.createButton().click();
        factory.createCheckBox().check();
    }
}