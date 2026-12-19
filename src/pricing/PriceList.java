package pricing;

import java.util.ArrayList;
import java.util.List;

   // Uygulanabilir fiyat ayarlamalarini (indirim ve kampanyalarini) tutan liste sinifi
public class PriceList {
    private final List<PriceAdjustment> adjustments;

    public PriceList() {
        this.adjustments = new ArrayList<>();
    }

    // Yeni fiyat ayarlamasini listeye ekler
    public void addAdjustment(PriceAdjustment adjustment) {
        if (adjustment == null) {
            throw new IllegalArgumentException("Eklenecek ayarlama null olamaz.");
        }
        adjustments.add(adjustment);
    }

    // Kayitli tum fiyat ayarlamalarini dondurur
    public List<PriceAdjustment> getAllAdjustments() {
        if (adjustments.isEmpty()) {
            throw new IllegalArgumentException("Fiyat ayarlama listesi bos.");
        }
        return adjustments;
    }

    // Verilen tutar icin gecerli olan ayarlamalari filtreler
    public List<PriceAdjustment> getApplicableAdjustments(double originalAmount) {
        if (originalAmount < 0) {
            throw new IllegalArgumentException("Tutar negatif olamaz.");
        }
        List<PriceAdjustment> applicable = new ArrayList<>();
        for (PriceAdjustment adjustment : adjustments) {
            if (adjustment.isApplicable(originalAmount)) {
                applicable.add(adjustment);
            }
        }
        return applicable;
    }

    // Listedeki tum ayarlamalarin ozet bilgisini ekrana yazdirir
    public void printAdjustments() {
        if (adjustments.isEmpty()) {
            System.out.println("Tanimli indirim veya kampanya bulunmuyor.");
            return;
        }
        for (PriceAdjustment adjustment : adjustments) {
            System.out.println(adjustment.getAdjustmentSummary());
        }
    }
}