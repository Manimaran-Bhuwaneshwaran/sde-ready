import java.util.Map;
import java.util.Objects;

/**
 * Represents a Party (customer, vendor, etc.).
 */
public class Party {

    private String name;
    private String type;
    private String accountNumber;
    private String branchId;
    private Map<String, String> misc;

    /** ---------------------------------------------------------
     *  No‑argument constructor (required by many frameworks)
     *  ------------------------------------------------------- */
    public Party() {
        // optionally initialise collections to avoid NPEs
        // this.misc = new HashMap<>();
    }

    /** ---------------------------------------------------------
     *  All‑arguments constructor
     *  ------------------------------------------------------- */
    public Party(String name,
                 String type,
                 String accountNumber,
                 String branchId,
                 Map<String, String> misc) {
        this.name = name;
        this.type = type;
        this.accountNumber = accountNumber;
        this.branchId = branchId;
        this.misc = misc;
    }

    /** ---------------------------------------------------------
     *  Getters / Setters
     *  ------------------------------------------------------- */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public Map<String, String> getMisc() {
        return misc;
    }

    public void setMisc(Map<String, String> misc) {
        this.misc = misc;
    }

    /** ---------------------------------------------------------
     *  toString – useful for debugging / logging
     *  ------------------------------------------------------- */
    @Override
    public String toString() {
        return "Party{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", branchId='" + branchId + '\'' +
                ", misc=" + misc +
                '}';
    }

    /** ---------------------------------------------------------
     *  (Optional) equals & hashCode – often added together with
     *  the methods above when the object will be stored in collections.
     *  ------------------------------------------------------- */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Party)) return false;
        Party party = (Party) o;
        return Objects.equals(name, party.name) &&
               Objects.equals(type, party.type) &&
               Objects.equals(accountNumber, party.accountNumber) &&
               Objects.equals(branchId, party.branchId) &&
               Objects.equals(misc, party.misc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type, accountNumber, branchId, misc);
    }
}