package payments;

import java.util.List;

import pricing.PriceAdjustment;

// Odeme akisini yoneten ve polimorfizmi koordine eden sinif
public class PaymentManager {
    private final PaymentHistory history;

    public PaymentManager(PaymentHistory history) {
        if (history == null) {
            throw new IllegalArgumentException("Odeme gecmisi (PaymentHistory) bos olamaz.");
        }
        this.history = history;
    }

    // Herhangi bir Payment alt sinifini (CashPayment, CardPayment vb.) polimorfik olarak isler
    // Basarili olursa gecmise ekler
    public boolean executePayment(Payment payment) {
        if (payment == null) {
            throw new IllegalArgumentException("Odeme nesnesi bos olamaz.");
        }

        boolean processed = payment.processPayment();
        if (processed) {
            history.addPayment(payment);
        }
        return processed;
    }

    // Fiyat duzenlemesi (indirim veya kampanya) uygulayarak odeme alir
    public boolean executePaymentWithAdjustment(Payment payment, PriceAdjustment adjustment) {
        if (payment == null) {
            throw new IllegalArgumentException("Odeme nesnesi bos olamaz.");
        }

        if (adjustment != null) {
            double currentAmount = payment.getPaymentAmount();
            double adjustedAmount = adjustment.applyAdjustment(currentAmount);
            payment.setPaymentAmount(adjustedAmount);
            System.out.println("[FIYAT DUZENLEME] Yeni tutar: " + adjustedAmount + " TL");
        }

        return executePayment(payment);
    }

    // ID uzerinden odeme bulup iade islemini tetikler
    public boolean refundPaymentById(String paymentId) {
        
    	if (paymentId == null || paymentId.isBlank()) {
            throw new IllegalArgumentException("Odeme ID'si bos olamaz.");
        }

        Payment target = history.getPaymentById(paymentId);
        if (target == null) {
            throw new IllegalArgumentException("Kayit bulunamadi. ID: " + paymentId);
        }

        return target.refundPayment();
    }

    // Birden fazla odemeyi sirayla calistirir. Hatalı kayıt digerini durdurmaz
    public void processBatchPayments(List<Payment> payments) {
        if (payments == null) {
            throw new IllegalArgumentException("Odeme listesi bos olamaz.");
        }
        if (payments.isEmpty()) {
            System.out.println("[BILGI] Islenecek odeme listesi bos.");
            return;
        }

        for (Payment payment : payments) {
        	try {
        		executePayment(payment);
        	}catch(IllegalArgumentException ex) {
        		System.out.println("[HATA] Odeme islenmedi: "+ex.getMessage());
        		
        	}
            
        }
    }

    public PaymentHistory getHistory() {
        return history;
    }
}