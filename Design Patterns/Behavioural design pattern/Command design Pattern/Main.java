/******************************************************************************

Command design Pattern

Participents
Command - contract
Concreate Command - Command's implementation
Receiver - recives the command as argument
Subject - mutated by Receiver

Remote controll to ON-OFF Light
------------------------------
Light - Subject - has turnOn, turnOff behaviours
Remote - Light will be assigned then command will be executed
Command - has execute and undo behaviours
ToggleLightCommand - 

*******************************************************************************/
interface Command {
    public void execute();
    public void undo();
}
class Light {
    private boolean on;
    public Light() {
        this.on = false;
    }
    public void turnOn() {
        this.on = true;
        System.out.println("Lights ON");
    }
    public void turnOff() {
        this.on = false;
        System.out.println("Lights OFF");
    }
    public boolean isOn() {
        return this.on;
    }
}
class ToggleLightCommand implements Command {
    private Light light;
    private boolean prevState = false;
    public ToggleLightCommand(Light light) {
        this.light = light;
    }
    public void execute() {
        this.prevState = this.light.isOn();
        if(this.prevState) {
            this.light.turnOff();
        } else {
            this.light.turnOn();
        }
    }
    public void undo() {
        if(this.prevState) {
            this.light.turnOn();
        } else {
            this.light.turnOff();
        }
        this.prevState = this.light.isOn();
    }
}
class Remote {
    private Command command;
    public Remote(Command command) {
        this.command = command;
    }
    public void toggle() {
        this.command.execute();
    }
    public void revert() {
        this.command.undo();
    }
}
public class Main
{
	public static void main(String[] args) {
		Remote remote = new Remote(new ToggleLightCommand(new Light()));
		remote.toggle();
		remote.toggle();
		remote.revert();
	}
}
