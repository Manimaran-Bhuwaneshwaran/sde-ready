import java.util.*;

public final class Profile {
    private final String name;
    private final String email;
    private final String about;
    private final List<String> skills;
    private final List<Work> experience;
    
    public Profile(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.about = builder.about;
        this.skills = Collections.unmodifiableList(new ArrayList<>(builder.skills));
        this.experience = Collections.unmodifiableList(new ArrayList<>(builder.experience));
    }
    
    public String getName() {
        return this.name;
    }
    public String getEmail() {
        return this.email;
    }
    public String getAbout() {
        return this.about;
    }
    public List<String> getSkills() {
        return this.skills;
    }
    public List<Work> getExperience() {
        return this.experience;
    }
    
    public String toString() {
        return "Profile: {"+
        "\n\t name: " + this.name + "," +
        "\n\t email: " + this.email + "," +
        "\n\t about: " + this.about + "," +
        "\n\t skills: " + this.skills + "," +
        "\n\t experience: " + this.experience + "\n}" ;
    }
    
    public static class Builder {
        
        private String name;
        private String email;
        private String about = "Add about here";
        private List<String> skills = new ArrayList<>();
        private List<Work> experience = new ArrayList<>();
        
        public Builder(String name, String email) {
            this.name = Objects.requireNonNull(name);
            this.email = Objects.requireNonNull(email);
        }
        public Builder withAbout(String about) {
            this.about = Objects.requireNonNull(about);
            return this;
        }
        public Builder addSkills(String skill) {
            this.skills.add(Objects.requireNonNull(skill));
            return this;
        }
        public Builder addExperience(Work work) {
            this.experience.add(Objects.requireNonNull(work));
            return this;
        }
        public Profile build() {
            return new Profile(this);
        }
    }
}