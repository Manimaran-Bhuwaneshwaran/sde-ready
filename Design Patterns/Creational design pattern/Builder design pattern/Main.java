/******************************************************************************

Builder (Creational design pattern)

Client -> Profile <>---> work

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
        
        Profile manimaran = new Profile.Builder("Manimaran","manimaran@gmail.com")
                .withAbout("5 years experienced java developer")
                .addSkills("Java")
                .addSkills("Spring Boot")
                .addSkills("MicroServices")
                .addExperience(new Work.Builder("Senior software engineer","BNP Paribas","May,2025", "Present")
                    .withDescription("Building payment solutions for UK")
                    .build())
                .addExperience(new Work.Builder("Information technology analyst","TCS","Feb,2021","May,2025")
                    .withDescription("Building payment solutions for US")
                    .build())
                .build();
                    
        System.out.println(manimaran);
	}
}
