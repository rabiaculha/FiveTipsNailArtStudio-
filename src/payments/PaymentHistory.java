package payments;

import java.util.ArrayList;
import java.util.List;

// Yapilan odemeleri saklayan ve sorgulayan geçmis sinifi
public class PaymentHistory {
    private final List<Payment> payments;

    public PaymentHistory() {
        this.payments = new ArrayList<>();
    }

    // Gecmis listesine yeni odeme kaydi ekler
    public void addPayment(Payment payment) {
        if (payment == null) {
            throw new IllegalArgumentException("Eklenecek odeme null olamaz.");
        }
        payments.add(payment);
    }

    // Tum odemeleri dondurur
    public List<Payment> getAllPayments() {
        return payments;
    }

    // Verilen ID'ye sahip odemeyi bulur
    public Payment getPaymentById(String paymentId) {
        if (paymentId == null || paymentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Odeme ID bos olamaz.");
        }
        for (Payment payment : payments) {
            if (paymentId.equals(payment.getPaymentId())) {
                return payment;
            }
        }
        return null;
    }

    // Verilen duruma gore odemeleri filtreler
    public List<Payment> getPaymentsByStatus(String status) {
        List<Payment> filtered = new ArrayList<>();
        if (status == null) {
            return filtered;
        }
        for (Payment payment : payments) {
            if (status.equalsIgnoreCase(payment.getPaymentStatus())) {
                filtered.add(payment);
            }
        }
        return filtered;
    }

    // Tamamlanan odemelerin toplam tutarini hesaplar
    public double getTotalCompletedAmount() {
        double total = 0.0;
        for (Payment payment : payments) {
            if ("TAMAMLANDI".equalsIgnoreCase(payment.getPaymentStatus())) {
                total += payment.getPaymentAmount();
            }
        }
        return total;
    }

    // Gecmisteki tum odemeleri ekrana yazdirir
    public void printHistory() {
        if (payments.isEmpty()) {
            System.out.println("Kayitli odeme bulunmuyor.");
            return;
        }
        for (Payment payment : payments) {
            System.out.println(payment);
        }
    }
}