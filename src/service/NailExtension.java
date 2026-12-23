package service;

public class NailExtension extends Service {

    public NailExtension(int serviceId, double price, int estimatedDuration) {
        super(serviceId, "Protez Tırnak", price, estimatedDuration);
    }

    @Override
    public int calculateDuration() {
        return getEstimatedDuration();
    }
}
