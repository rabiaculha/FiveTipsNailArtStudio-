package main;

import service.ServiceManager;
import service.Manicure;
import service.Pedicure;
import service.GelPolish;

public class TestServiceManager {

    public static void main(String[] args) {

        ServiceManager manager = new ServiceManager();

        Manicure manicure = new Manicure(1, 500, 30);
        Pedicure pedicure = new Pedicure(2, 600, 40);
        GelPolish gelPolish = new GelPolish(3, 800, 60);

        // Hizmet ekleme
        manager.addService(manicure);
        manager.addService(pedicure);
        manager.addService(gelPolish);

        // Hizmetleri listeleme
        System.out.println("\n--- HİZMET LİSTESİ ---");
        manager.listServices();

        // Hizmet silme
        System.out.println("\n--- HİZMET SİLME ---");
        manager.removeService(2);

        // Güncel listeyi gösterme
        System.out.println("\n--- GÜNCEL HİZMET LİSTESİ ---");
        manager.listServices();
    }
}
