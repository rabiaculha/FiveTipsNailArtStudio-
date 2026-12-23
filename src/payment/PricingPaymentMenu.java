package payment;

import java.util.Scanner;

public class PricingPaymentMenu {

    public void start(Scanner scanner) {
        while (true) {
            System.out.println("\n=== FİYATLANDIRMA VE ÖDEME ===");
            System.out.println("1. Fiyat Hesapla");
            System.out.println("2. Kampanyaları Görüntüle");
            System.out.println("3. Ödeme Yap");
            System.out.println("4. Ödeme Geçmişi");
            System.out.println("5. İade İşlemi");
            System.out.println("0. Ana Menüye Dön");
            System.out.print("Seçiminiz: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    calculatePrice(scanner);
                    break;
                case "2":
                    showCampaigns();
                    break;
                case "3":
                    makePayment(scanner);
                    break;
                case "4":
                    showPaymentHistory();
                    break;
                case "5":
                    refundPayment(scanner);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Geçersiz seçim.");
            }
        }
    }

    private void calculatePrice(Scanner scanner) {
        System.out.println("Fiyat hesaplama ekranı.");
    }

    private void showCampaigns() {
        System.out.println("Kampanyalar listeleniyor.");
    }

    private void makePayment(Scanner scanner) {
        System.out.println("Ödeme ekranı.");
    }

    private void showPaymentHistory() {
        System.out.println("Ödeme geçmişi listeleniyor.");
    }

    private void refundPayment(Scanner scanner) {
        System.out.println("İade ekranı.");
    }
}