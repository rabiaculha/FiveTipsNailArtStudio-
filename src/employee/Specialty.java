package employee;

public class Specialty implements java.io.Serializable {

    private String specialtyName;
    private String description;

    public Specialty(String specialtyName, String description) {
        this.specialtyName = specialtyName;
        this.description = description;
    }

    public String getSpecialtyName() {
        return specialtyName;
    }

    public void setSpecialtyName(String specialtyName) {
        this.specialtyName = specialtyName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void displaySpecialty() {
        System.out.println("Uzmanlık: " + specialtyName);
        System.out.println("Açıklama: " + description);
    }
}
