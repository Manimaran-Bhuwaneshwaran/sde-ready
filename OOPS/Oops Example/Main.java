/*****************************************************************************
 Opps Examples

*******************************************************************************/
import java.util.Arrays;
class Animal {
    private String name;
    
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
}

interface Developer {
    public void natureOfWork();
}
class WebDeveloper implements Developer {
    private String name;
    
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    @Override 
    public void natureOfWork() {
        System.out.println("Web development");
    }
}
class APIDeveloper implements Developer {
    @Override 
    public void natureOfWork() {
        System.out.println("API development");
    }
}
class FullStackDeveloper implements Developer {
    @Override 
    public void natureOfWork() {
        System.out.println("Full stack development");
    }
}
class Application {
    public void run(String arg) {
        System.out.format("Running application with %s argument\n", arg);
    }
    public void run(String[] args) {
        System.out.format("Running application with %s argument(s)\n", Arrays.toString(args));
    }
    public void run(String arg1, String arg2) {
        System.out.format("Running application with %s and %s arguments\n", arg1, arg2);
    }
}
public class Main
{
	public static void main(String[] args) {
	    /*
        class Animal - name, getName, setName
        object animal 
        Encapsulation - private variables(name), and public getter(getName) and setters(setName)
        */
		Animal animal = new Animal();
		animal.setName("Lion");
		System.out.println(animal.getName());
		System.out.println();
		
		/*
		 Abstraction - Developer interface, WebDeveloper class defines natureOfWork that was declared in developer interface
		 Inheritance - WebDeveloper class implements Developer interface. (Single inherittance)
		               WebDeveloper class acquring contract mentod(s) from Developer interface
		*/
		WebDeveloper webDeveloper = new WebDeveloper();
		webDeveloper.setName("Manimaran");
		
		System.out.println(webDeveloper.getName());
		webDeveloper.natureOfWork();
		System.out.println();
		/*
		Polymorphism - Developer interface, APIDeveloper class, FullStackDeveloper class
		Both the classes APIDeveloper and FullStackDeveloper has different implementation for natureOfWork contarct method
		method overridding / Runtime Polymorphism used here
		*/
		Developer developer = new APIDeveloper();
		developer.natureOfWork();
		developer = new FullStackDeveloper();
		developer.natureOfWork();
		System.out.println();
		/*
		Polymorphism - Application has different implementation(s) for run method with different argument(s)
		method overloading / Compiletime Polymorphism used here
		*/
		Application application = new Application();
		application.run("CMD");
		application.run("java", "-jar app.jar");
		application.run(new String[]{"java", "-jar app.jar", "--server.port=8080"});
		System.out.println();
	}
}
