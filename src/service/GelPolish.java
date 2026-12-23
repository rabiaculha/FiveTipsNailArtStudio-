package service;

public class GelPolish extends Service {

    public GelPolish(int serviceId, double price, int estimatedDuration) {
        super(serviceId, "Kalıcı Oje", price, estimatedDuration);
    }

    @Override
    public int calculateDuration() {
        return getEstimatedDuration();
    }
}
