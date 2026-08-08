public class WinGUIFactory implements GUIFactory {
    public Button createButton() {
        return new WinButton();
    }
    public CheckBox createCheckBox() {
        return new WinCheckBox();
    }
}