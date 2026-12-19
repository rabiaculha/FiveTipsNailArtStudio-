package pricing;

// Ham tutar uzerinden indirim ve kampanya hesaplamalarini yapan sinif
public class PriceCalculator {

    // Tek bir fiyat ayarlamasi uygulayarak son tutari hesaplar
    public double calculateFinalPrice(double originalAmount, PriceAdjustment adjustment) {
        if (originalAmount < 0) {
            throw new IllegalArgumentException("Ham tutar negatif olamaz.");
        }
        if (adjustment == null || !adjustment.isApplicable(originalAmount)) {
            return originalAmount;
        }
        return adjustment.applyAdjustment(originalAmount);
    }

    // Listedeki tum gecerli ayarlamalari sirayla uygulayarak son tutari dondurur
    public double calculateFinalPriceWithList(double originalAmount, PriceList priceList) {
        if (originalAmount < 0) {
            throw new IllegalArgumentException("Ham tutar negatif olamaz.");
        }
        if (priceList == null) {
            throw new IllegalArgumentException("Fiyat listesi null olamaz.");
        }
        double currentAmount = originalAmount;
        for (PriceAdjustment adjustment : priceList.getApplicableAdjustments(currentAmount)) {
        	if(adjustment.isApplicable(currentAmount)) {
        		 currentAmount = adjustment.applyAdjustment(currentAmount);
        	}
           
        }
        return currentAmount < 0 ? 0.0 : currentAmount;
    }

    // Toplam ne kadar indirim yapildigini hesaplar
    public double calculateTotalSavings(double originalAmount, PriceList priceList) {
        double finalPrice = calculateFinalPriceWithList(originalAmount, priceList);
        double savings = originalAmount - finalPrice;
        return savings < 0 ? 0.0 : savings;
    }

    // Fiyat hesaplama ozetini ekrana yazdirir
    public void printCalculationSummary(double originalAmount, PriceList priceList) {
        double finalPrice = calculateFinalPriceWithList(originalAmount, priceList);
        double savings = calculateTotalSavings(originalAmount, priceList);
        System.out.println("Ham Tutar: " + originalAmount + " TL | Toplam Indirim: " + savings + " TL | Net Tutar: " + finalPrice + " TL");
    }
}