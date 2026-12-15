package employee;

public class SeniorArtist extends NailArtist {

    private int experienceYears;

    public SeniorArtist(int employeeId, String name,
                        String phone, String email,
                        Specialty specialty, int experienceYears) {

        super(employeeId, name, phone, email, specialty);
        this.experienceYears = experienceYears;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public void displaySeniorInfo() {
        displayArtistInfo();
        System.out.println("Deneyim Yılı: " + experienceYears);
    }
}
