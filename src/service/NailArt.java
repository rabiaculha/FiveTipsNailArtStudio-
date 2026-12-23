
package service;

public class NailArt extends Service {

    public NailArt(int serviceId, double price, int estimatedDuration) {
        super(serviceId, "Nail Art", price, estimatedDuration);
    }

    @Override
    public int calculateDuration() {
        return getEstimatedDuration();
    }
}