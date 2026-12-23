package service;

public class Manicure extends Service {

    public Manicure(int serviceId, double price, int estimatedDuration) {
        super(serviceId, "Manikür", price, estimatedDuration);
    }

    @Override
    public int calculateDuration() {
        return getEstimatedDuration();
    }
}
