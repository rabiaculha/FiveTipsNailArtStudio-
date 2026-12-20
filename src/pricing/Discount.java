package pricing;

// Yuzdelik indirimleri temsil eden ve fiyat ayarlama arayuzunu uygulayan sinif
public class Discount implements PriceAdjustment {
    private String discountName;
    private double discountRate;
    private double minimumAmount;

    public Discount(String discountName, double discountRate, double minimumAmount) {
        if (discountRate < 0 || discountRate > 100) {
            throw new IllegalArgumentException("Indirim orani 0 ile 100 arasinda olmalidir.");
        }
        if (minimumAmount < 0) {
            throw new IllegalArgumentException("Minimum tutar negatif olamaz.");
        }
        this.discountName = discountName;
        this.discountRate = discountRate;
        this.minimumAmount = minimumAmount;
    }
   

    // Indirim yuzdesini dondurur
    public double getDiscountRate() {
        return discountRate;
    }

    // Minimum gecerlilik tutarini dondurur
    public double getMinimumAmount() {
        return minimumAmount;
    }

    // Tutar sinirin altindaysa eksik kalan tutari dondurur
    public double getShortfallAmount(double originalAmount) {
        if (originalAmount < 0) {
            throw new IllegalArgumentException("Tutar negatif olamaz.");
        }
        if (originalAmount >= minimumAmount) {
            return 0.0;
        }
        return minimumAmount - originalAmount;
    }

    // Ayarlamanin verilen tutar icin gecerli olup olmadigini kontrol eder
    @Override
    public boolean isApplicable(double originalAmount) {
        return originalAmount >= 0 && originalAmount >= minimumAmount && discountRate > 0;
    }

    // Uygulanacak indirim tutarini hesaplar
    @Override
    public double calculateAdjustmentAmount(double originalAmount) {
        if (originalAmount < 0) {
            throw new IllegalArgumentException("Tutar negatif olamaz.");
        }
        if (!isApplicable(originalAmount)) {
            return 0.0;
        }
        return originalAmount * (discountRate / 100.0);
    }

    // Tutara indirimi uygular ve yeni fiyati dondurur
    @Override
    public double applyAdjustment(double originalAmount) {
        double discountAmount = calculateAdjustmentAmount(originalAmount);
        double result = originalAmount - discountAmount;
        return result < 0 ? 0.0 : result;
    }

    // İndirim adini dondurur
    @Override
    public String getAdjustmentName() {
        return discountName;
    }

    // İndirim hakkinda kisa ozet bilgi dondurur
    @Override
    public String getAdjustmentSummary() {
        return discountName + " (%" + discountRate + " indirim, min: " + minimumAmount + " TL)";
    }
}