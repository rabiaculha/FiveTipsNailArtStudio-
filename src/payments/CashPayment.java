package payments;

// Nakit odemeleri temsil eden sinif
public class CashPayment extends Payment {
    private double givenAmount;

    public CashPayment(String customerName, double amount, double givenAmount) {
        super(customerName, amount);
        if(givenAmount < 0) {
        	throw new IllegalArgumentException("Verilen nakit tutar negatif olamaz");
        }
        this.givenAmount = givenAmount;
    }

    // Verilen nakit tutarin odeme tutarina yetip yetmedigini kontrol eder
    public boolean hasEnoughCash() {
        return givenAmount >= getPaymentAmount();
    }

    // Verilen nakit fazlaysa para ustunu hesaplar, degilse 0.0 dondurur
    public double calculateChange() {
        if (!hasEnoughCash()) {
            return 0.0;
        }
        return givenAmount - getPaymentAmount();
    }

    // Verilen nakit eksikse gereken eksik tutari dondurur, degilse 0.0 dondurur
    public double getMissingAmount() {
        if (hasEnoughCash()) {
            return 0.0;
        }
        return getPaymentAmount() - givenAmount;
    }
 
    // Verilen nakit, para ustu veya eksik tutar bilgisini ozet olarak dondurur
    public String getCashSummary() {
        if (hasEnoughCash()) {
            return "Verilen Nakit: " + givenAmount + " TL | Para Ustu: " + calculateChange() + " TL";
        }
        return "Verilen Nakit: " + givenAmount + " TL | Eksik Tutar: " + getMissingAmount() + " TL";
    }
 
     // Odeme yontemi adini dondurur
    @Override
    public String getPaymentMethodName() {
        return "Nakit";
    }

    // Odeme tutarinin gecerli olup olmadigini kontrol eder
    @Override
    public boolean validatePayment() {
        return getPaymentAmount() > 0;
    }

 // Nakit odemeyi isler; tutar gecersizse veya nakit yetersizse hata firlatir
    @Override
    public boolean processPayment() {
        if (!validatePayment()) {
            throw new IllegalArgumentException("Odeme tutari sifirdan buyuk olmalidir.");
        }
        if (!hasEnoughCash()) {
            throw new IllegalArgumentException("Verilen nakit tutar odeme icin yeterli degil.");
        }
        assignPaymentId();
        this.status = "TAMAMLANDI";
        System.out.println(getPaymentMethodName() +" yontemi ile "+getPaymentAmount()  +" TL odemesi tamamlandi ( Musteri: " + customerName + " | Para ustu: " + calculateChange() + " TL)");
        return true;
    }
}