package employee;

public class JuniorArtist extends NailArtist {

    private int trainingMonths;

    public JuniorArtist(int employeeId, String name,
                        String phone, String email,
                        Specialty specialty, int trainingMonths) {

        super(employeeId, name, phone, email, specialty);
        this.trainingMonths = trainingMonths;
    }

    public int getTrainingMonths() {
        return trainingMonths;
    }

    public void setTrainingMonths(int trainingMonths) {
        this.trainingMonths = trainingMonths;
    }

    public void displayJuniorInfo() {
        displayArtistInfo();
        System.out.println("Eğitim Süresi (Ay): " + trainingMonths);
    }
}
