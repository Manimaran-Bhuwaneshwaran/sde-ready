import java.util.*;

public final class Work {
    private final String tittle;
    private final String organization;
    private final String description;
    private final String from;
    private final String to;
    
    public Work(Builder builder) {
        this.tittle = builder.tittle;
        this.organization = builder.organization;
        this.description = builder.description;
        this.from = builder.from;
        this.to = builder.to;
    }
    
    public String getTittle() {
        return this.tittle;
    }
    public String getOrganization() {
        return this.organization;
    }
    public String getDescription() {
        return this.description;
    }
    public String getFrom() {
        return this.from;
    }
    public String getTo() {
        return this.to;
    }
    
    public String toString() {
        return "\n\t\t Work: {" +
        "\n\t\t\t title: " + this.tittle + "," +
        "\n\t\t\t organization: " + this.organization + "," +
        "\n\t\t\t from: " + this.from + "," +
        "\n\t\t\t to: " + this.to + "," +
        "\n\t\t\t description: " + this.description + "\n\t\t} \n\t";
    }
    
    public static class Builder {
        
        private String tittle;
        private String organization;
        private String description = "add description here";
        private String from;
        private String to;
        
        public Builder(String tittle, String organization, String from, String to) {
            this.tittle = Objects.requireNonNull(tittle);
            this.organization = Objects.requireNonNull(organization);
            this.from = Objects.requireNonNull(from);
            this.to = Objects.requireNonNull(to);
        }
        
        public Builder withDescription(String description) {
            this.description = Objects.requireNonNull(description);
            return this;
        }
        
        public Work build() {
            return new Work(this);
        }
    }
}