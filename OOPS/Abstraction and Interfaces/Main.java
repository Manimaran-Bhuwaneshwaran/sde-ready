
/******************************************************************************

Abstraction and Interfaces

*******************************************************************************/
interface Associate {
    public static final String companyId = "MAM FLIMS";
    public void role();
    public void primaryJob();
    static void whatYouDo() {
        System.out.println("Flim making");
    }
    default void whoAmI() {
        System.out.println("Associate");
    }
}
class EditingAssociate implements Associate {
    @Override
    public void role() {
        System.out.println("Editor");
    }
    @Override
    public void primaryJob() {
        System.out.println("Editing");
    }
}
class CinimatoAssociate implements Associate {
    @Override
    public void role() {
        System.out.println("Cinimatorgrapher");
    }
    @Override
    public void primaryJob() {
        System.out.println("Shooting");
    }
}
public class Main
{
	public static void main(String[] args) {
	    /******************************************************************************

        1. Interface examples - up-cast, down-cast, default & static methods
        
        *******************************************************************************/
		Associate associate = new EditingAssociate(); // up-casting
		System.out.println(associate.companyId);
		associate.whoAmI();
		Associate.whatYouDo();
		drillDown(associate);
		
		associate = new CinimatoAssociate();
		System.out.println(associate.companyId);
		associate.whoAmI();
		Associate.whatYouDo();
		drillDown(associate);
		
	    /******************************************************************************

        2. abstract class examples - shared state and abstract and conceret methods
        
        *******************************************************************************/
		Editor editor = new VFXEditior();
		editor.edit();
		editor.export();
		
		editor = new SoundEditior();
		editor.edit();
		editor.export();
	}
	public static void drillDown(Associate associate) {
	    if( associate instanceof EditingAssociate) {
            System.out.println("EditingAssociate");
		    EditingAssociate editingAssociate = (EditingAssociate) associate; // down-cating
    		editingAssociate.role();
    		editingAssociate.primaryJob();
            System.out.println("=============");
		} else if (associate instanceof CinimatoAssociate) {
            System.out.println("CinimatoAssociate");
		    CinimatoAssociate cinimatoAssociate = (CinimatoAssociate) associate; // down-cating
    		cinimatoAssociate.role();
    		cinimatoAssociate.primaryJob();
            System.out.println("=============");
		}
	}
}

abstract class Editor {
    private String job;
    public void setJob(String job) {
        this.job = job;
    }
    abstract void jobNature();
    public void edit() {
        System.out.format("%s. I am editing\n", this.job);
    }
    public void export() {
        System.out.format("%s. I am exporting\n", this.job);
    }
}
class VFXEditior extends Editor {
    VFXEditior() {
        jobNature();
    }
    void jobNature() {
        this.setJob("VFX Handling");
    }
}
class SoundEditior extends Editor {
    SoundEditior() {
        jobNature();
    }
    void jobNature() {
        this.setJob("Sound Handling");
    }
}
