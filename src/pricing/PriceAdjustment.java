package pricing;
// Fiyatlara uygulanacak indirim ve kampanyalar icin ortak arayuz
public interface PriceAdjustment {

    // Tutara ayarlamayi uygular ve yeni fiyati dondurur
    double applyAdjustment(double originalAmount);

    // Uygulanacak indirim veya fark tutarini hesaplar
    double calculateAdjustmentAmount(double originalAmount);

    // Ayarlamanin verilen tutar icin gecerli olup olmadigini kontrol eder
    boolean isApplicable(double originalAmount);

    // Indirim veya kampanya adini dondurur
    String getAdjustmentName();

    // Ayarlama hakkinda kisa ozet bilgi dondurur
    String getAdjustmentSummary();
}