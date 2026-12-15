import employee.Specialty;
import employee.JuniorArtist;

public class TestJuniorArtist {

    public static void main(String[] args) {

        Specialty specialty = new Specialty(
                "Manikür",
                "El ve tırnak bakımı"
        );

        JuniorArtist junior = new JuniorArtist(
                3,
                "Zeynep Demir",
                "05551112233",
                "zeynep@gmail.com",
                specialty,
                4
        );

        junior.displayJuniorInfo();
    }
}
