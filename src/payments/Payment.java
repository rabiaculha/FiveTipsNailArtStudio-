package payments;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Ortak odeme yapisini tanimlayan soyut sinif
public abstract class Payment implements Payable {
    private static int counter = 100; // Her yeni odeme icin artan sayaç (cakısma olmaz)

    protected String paymentId;
    protected String customerName;
    protected double amount;
    protected String status; // "BEKLIYOR", "TAMAMLANDI", "IADE_EDILDI", "BASARISIZ"
    protected LocalDateTime paymentDate;

    public Payment(String customerName, double amount) {
        this.customerName = customerName;
        this.amount = amount;
        this.status = "BEKLIYOR";
        this.paymentDate = LocalDateTime.now();
    }
    protected void assignPaymentId() {
    	this.paymentId="PAY-"+counter++;
    }
    
    public String getPaymentId() {
        return paymentId;
    }

    public String getPaymentStatus() {
        return status;
    }

    public double getPaymentAmount() {
        return amount;
    }
    public void setPaymentAmount(double amount) {
    	if(amount<0) {
    		throw new IllegalArgumentException("Odeme tutarı negatif olamaz.");
    	}
    	this.amount=amount;
    	
    }

    // Alt sınıfların zorunlu olarak tanımlayacağı soyut metotlar
    public abstract String getPaymentMethodName();

    public abstract boolean validatePayment();

    @Override
    public abstract boolean processPayment();

    @Override
    public boolean refundPayment() {
        if ("TAMAMLANDI".equals(this.status)) {
            this.status = "IADE_EDILDI";
            System.out.println("[IADE] Odeme ID: " + paymentId + " icin " + amount + " TL iade edildi.");
            return true;
        }
        System.out.println("[HATA] Sadece tamamlanmış odemeler iade edilebilir.");
        return false;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return "ID: " + getPaymentId()+ " | Tur: " + getPaymentMethodName() + " | Musteri: " + customerName
                + " | Tutar: " + getPaymentAmount() + " TL | Durum: " +  getPaymentStatus() + " | Tarih: " + paymentDate.format(formatter);
    }
}