
package employee;

public class NailArtist extends Employee implements Specializable {

    private Specialty specialty;

    public NailArtist(int employeeId, String name,
                      String phone, String email,
                      Specialty specialty) {

        super(employeeId, name, phone, email);
        this.specialty = specialty;
    }

    public Specialty getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    public void displayArtistInfo() {
        displayInfo();
        specialty.displaySpecialty();
    }
    @Override
    public void displaySpecialty() {
        specialty.displaySpecialty();
    }
}
