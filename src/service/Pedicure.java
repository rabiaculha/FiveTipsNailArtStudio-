package service;

public class Pedicure extends Service {

    public Pedicure(int serviceId, double price, int estimatedDuration) {
        super(serviceId, "Pedikür", price, estimatedDuration);
    }

    @Override
    public int calculateDuration() {
        return getEstimatedDuration();
    }
}
