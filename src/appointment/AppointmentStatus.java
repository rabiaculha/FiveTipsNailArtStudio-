package appointment;

public enum AppointmentStatus {
    PENDING("Beklemede"),
    CONFIRMED("Onaylandı"),
    CANCELLED("İptal edildi"),
    COMPLETED("Tamamlandı");

    private final String displayName;

    AppointmentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
