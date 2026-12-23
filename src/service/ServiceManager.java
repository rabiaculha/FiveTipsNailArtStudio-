package service;

import java.util.ArrayList;

public class ServiceManager {

    private ArrayList<Service> services = new ArrayList<>();

    public void addService(Service service) {
        services.add(service);
        System.out.println("Hizmet başarıyla eklendi.");
    }

    public void listServices() {

        if (services.isEmpty()) {
            System.out.println("Henüz hizmet bulunmuyor.");
            return;
        }

        for (Service service : services) {
            service.displayServiceInfo();
            System.out.println("--------------------");
        }
    }

    public void removeService(int serviceId) {

        for (int i = 0; i < services.size(); i++) {

            if (services.get(i).getServiceId() == serviceId) {
                services.remove(i);
                System.out.println("Hizmet silindi.");
                return;
            }
        }

        System.out.println("Hizmet bulunamadı.");
    }
}
