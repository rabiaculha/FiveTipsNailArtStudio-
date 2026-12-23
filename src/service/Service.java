
package service;

public abstract class Service implements java.io.Serializable {

    private int serviceId;
    private String serviceName;
    private double price;
    private int estimatedDuration;

    public Service(int serviceId, String serviceName,
                   double price, int estimatedDuration) {

        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.price = price;
        setEstimatedDuration(estimatedDuration);
    }

    public int getServiceId() {
        return serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getEstimatedDuration() {
        return estimatedDuration;
    }

    public void setEstimatedDuration(int estimatedDuration) {
        if (estimatedDuration < 1 || estimatedDuration > 60) {
            throw new IllegalArgumentException("Hizmet süresi 1–60 dakika arasında olmalıdır.");
        }
        this.estimatedDuration = estimatedDuration;
    }

    public abstract int calculateDuration();

    public void displayServiceInfo() {
        System.out.println("Hizmet ID: " + serviceId);
        System.out.println("Hizmet Adı: " + serviceName);
        System.out.println("Fiyat: " + price + " TL");
        System.out.println("Tahmini Süre: " + estimatedDuration + " dakika");
    }
}

