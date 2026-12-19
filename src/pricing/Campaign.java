package pricing;
// Belirli tutarin uzerinde indirim saglayan kampanya sinifi
public class Campaign implements PriceAdjustment {
    private String campaignName;
    private double bonusAmount;
    private double minimumAmount;

    public Campaign(String campaignName, double bonusAmount, double minimumAmount) {
        if (bonusAmount < 0) {
            throw new IllegalArgumentException("Kampanya tutari negatif olamaz.");
        }
        if (minimumAmount < 0) {
            throw new IllegalArgumentException("Minimum tutar negatif olamaz.");
        }
        this.campaignName = campaignName;
        this.bonusAmount = bonusAmount;
        this.minimumAmount = minimumAmount;
    }
    
      // Kampanya bonus/indirim tutarini dondurur
    public double getBonusAmount() {
        return bonusAmount;
    }

    // Kampanyanin gecerli olmasi icin gereken minimum tutari dondurur
    public double getMinimumAmount() {
        return minimumAmount;
    }

    // Verilen tutarin kampanya alt limitine ulasmasi icin gereken eksik tutari hesaplar
    public double getAmountNeededForMinimum(double currentAmount) {
        if (currentAmount < 0) {
            throw new IllegalArgumentException("Tutar negatif olamaz.");
        }
        if (currentAmount >= minimumAmount) {
            return 0.0;
        }
        return minimumAmount - currentAmount;
    }

   
    // Kampanyanin verilen tutar icin gecerli olup olmadigini kontrol eder
    @Override
    public boolean isApplicable(double originalAmount) {
        return originalAmount >= 0 && originalAmount >= minimumAmount && bonusAmount > 0;
    }

    // Kampanya kapsaminda dusulcek tutari hesaplar
    @Override
    public double calculateAdjustmentAmount(double originalAmount) {
        if (originalAmount < 0) {
            throw new IllegalArgumentException("Tutar negatif olamaz.");
        }
        if (!isApplicable(originalAmount)) {
            return 0.0;
        }
        return bonusAmount > originalAmount ? originalAmount : bonusAmount;
    }

    // Tutara kampanyayi uygular ve yeni fiyati dondurur
    @Override
    public double applyAdjustment(double originalAmount) {
        double reduction = calculateAdjustmentAmount(originalAmount);
        return originalAmount - reduction;
    }

    // Kampanya adini dondurur
    @Override
    public String getAdjustmentName() {
        return campaignName;
    }

    // Kampanya hakkinda kisa ozet bilgi dondurur
    @Override
    public String getAdjustmentSummary() {
        return campaignName + " (" + bonusAmount + " TL kampanya indirimi, min: " + minimumAmount + " TL)";
    }
}
