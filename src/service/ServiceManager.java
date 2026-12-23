package service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ServiceManager {

    private ArrayList<Service> services = new ArrayList<>();

    public Service findService(int id) {
        for (Service service : services) {
            if (service.getServiceId() == id) return service;
        }
        return null;
    }

    public void restoreServices(List<Service> saved) {
        services.clear();
        services.addAll(saved);
    }

    public List<Service> getServices() {
        return Collections.unmodifiableList(services);
    }

    public void addService(Service service) {
        if (service == null || findService(service.getServiceId()) != null) {
            System.out.println("Hizmet boş olamaz ve ID benzersiz olmalıdır.");
            return;
        }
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
