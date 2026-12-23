package main;

import service.Manicure;
import service.Pedicure;
import service.GelPolish;
import service.NailArt;
import service.NailExtension;

public class TestService {

    public static void main(String[] args) {

        Manicure manicure = new Manicure(1, 500, 30);
        Pedicure pedicure = new Pedicure(2, 600, 40);
        GelPolish gelPolish = new GelPolish(3, 800, 60);
        NailArt nailArt = new NailArt(4, 1000, 90);
        NailExtension nailExtension = new NailExtension(5, 1500, 120);

        manicure.displayServiceInfo();
        System.out.println("Hesaplanan Süre: " + manicure.calculateDuration());

        pedicure.displayServiceInfo();
        System.out.println("Hesaplanan Süre: " + pedicure.calculateDuration());

        gelPolish.displayServiceInfo();
        System.out.println("Hesaplanan Süre: " + gelPolish.calculateDuration());

        nailArt.displayServiceInfo();
        System.out.println("Hesaplanan Süre: " + nailArt.calculateDuration());

        nailExtension.displayServiceInfo();
        System.out.println("Hesaplanan Süre: " + nailExtension.calculateDuration());
    }
}
