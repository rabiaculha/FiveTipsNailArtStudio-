import employee.Specialty;
import employee.SeniorArtist;

public class TestEmployee {
    public static void main(String[] args) {

        Specialty specialty = new Specialty(
                "Protez Tırnak",
                "Tırnak uzatma ve şekillendirme"
        );

        SeniorArtist senior = new SeniorArtist(
                2,
                "Ayşe Yılmaz",
                "05551234567",
                "ayse@gmail.com",
                specialty,
                5
        );

        senior.displaySeniorInfo();
        senior.displayInfo("Mehmet");
    }
}