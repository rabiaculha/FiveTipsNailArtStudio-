package payment;

import java.util.List;
import java.util.Scanner;

import payments.Payment;
import payments.PaymentHistory;
import payments.PaymentManager;
import payments.CardPayment;
import payments.CashPayment;

import pricing.PriceCalculator;
import pricing.PriceList;
import pricing.PriceAdjustment;
import pricing.Discount;
import pricing.Campaign;

import service.Service;
import service.ServiceManager;

public class PricingPaymentMenu {

    private final PaymentHistory paymentHistory;
    private final PaymentManager paymentManager;
    private final PriceCalculator priceCalculator;
    private final PriceList priceList;
    private final ServiceManager serviceManager;

    public PricingPaymentMenu(ServiceManager serviceManager) {
        if (serviceManager == null) {
            throw new IllegalArgumentException("ServiceManager null olamaz.");
        }

        this.serviceManager = serviceManager;
        this.paymentHistory = new PaymentHistory();
        this.paymentManager = new PaymentManager(paymentHistory);
        this.priceCalculator = new PriceCalculator();
        this.priceList = new PriceList();

        // Ornek indirim ve kampanyalar
        priceList.addAdjustment(
                new Discount("Ogrenci Indirimi", 10.0, 500.0)
        );

        priceList.addAdjustment(
                new Campaign("Protez Kampanyasi", 300.0, 1500.0)
        );
    }

    public void start(Scanner scanner) {

        while (true) {
            System.out.println("\n=== FIYATLANDIRMA VE ODEME ===");
            System.out.println("1. Fiyat Hesapla");
            System.out.println("2. Kampanyalari Goruntule");
            System.out.println("3. Odeme Yap");
            System.out.println("4. Odeme Gecmisi");
            System.out.println("5. Iade Islemi");
            System.out.println("0. Ana Menuye Don");
            System.out.print("Seciminiz: ");

            String choice = scanner.nextLine().trim();

            try {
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
                        System.out.println("Gecersiz secim.");
                }

            } catch (NumberFormatException e) {
                System.out.println("[HATA] Gecerli bir sayi girin.");

            } catch (IllegalArgumentException e) {
                System.out.println("[HATA] " + e.getMessage());
            }
        }
    }

    // Hizmet listesinden hizmet secme
    private Service selectService(Scanner scanner) {

        List<Service> services = serviceManager.getServices();

        if (services.isEmpty()) {
            System.out.println("Kayitli hizmet bulunmuyor.");
            return null;
        }

        System.out.println("\n=== HIZMET LISTESI ===");

        for (Service service : services) {
            System.out.println(
                    service.getServiceId() + ". "
                            + service.getServiceName()
                            + " - " + service.getPrice() + " TL"
            );
        }

        System.out.print("Hizmet ID secin: ");

        int serviceId = Integer.parseInt(scanner.nextLine().trim());

        Service selected = serviceManager.findService(serviceId);

        if (selected == null) {
            System.out.println("Hizmet bulunamadi.");
            return null;
        }

        return selected;
    }

    // 1. Fiyat hesaplama
    private void calculatePrice(Scanner scanner) {

        Service service = selectService(scanner);

        if (service == null) {
            return;
        }

        double originalAmount = service.getPrice();

        System.out.println("\nSecilen hizmet: " + service.getServiceName());
        System.out.println("Normal fiyat: " + originalAmount + " TL");

        priceCalculator.printCalculationSummary(
                originalAmount,
                priceList
        );
    }

    // 2. Kampanyalari goruntuleme
    private void showCampaigns() {

        System.out.println("\n=== INDIRIM VE KAMPANYALAR ===");
        priceList.printAdjustments();
    }

    // 3. Odeme yapma
    private void makePayment(Scanner scanner) {

        Service service = selectService(scanner);

        if (service == null) {
            return;
        }

        System.out.print("Musteri adi: ");
        String customerName = scanner.nextLine().trim();

        if (customerName.isEmpty()) {
            System.out.println("Musteri adi bos olamaz.");
            return;
        }

        double originalAmount = service.getPrice();

        System.out.println("Hizmet: " + service.getServiceName());
        System.out.println("Normal tutar: " + originalAmount + " TL");

        System.out.print("Indirim/kampanya uygulansin mi? (e/h): ");
        String applyPromo = scanner.nextLine().trim();

        double finalAmount = originalAmount;

        if ("e".equalsIgnoreCase(applyPromo)) {

            finalAmount = priceCalculator.calculateFinalPriceWithList(
                    originalAmount,
                    priceList
            );

            priceCalculator.printCalculationSummary(
                    originalAmount,
                    priceList
            );

        } else if (!"h".equalsIgnoreCase(applyPromo)) {
            System.out.println("Gecersiz secim.");
            return;
        }

        System.out.println("\nOdenecek tutar: " + finalAmount + " TL");

        System.out.println("\n1. Kredi / Banka Karti");
        System.out.println("2. Nakit");
        System.out.print("Seciminiz: ");

        String method = scanner.nextLine().trim();

        Payment payment;

        if ("1".equals(method)) {

            System.out.print("Kart sahibi: ");
            String cardHolder = scanner.nextLine().trim();

            System.out.println(
                    "NOT: Bu proje gercek banka islemi yapmaz. "
                            + "Test icin sahte kart bilgisi kullanin."
            );

            System.out.print("Test kart numarasi (16 hane): ");
            String cardNumber = scanner.nextLine().trim();

            payment = new CardPayment(
                    customerName,
                    finalAmount,
                    cardNumber,
                    cardHolder
            );

        } else if ("2".equals(method)) {

            System.out.print("Verilen nakit (TL): ");

            double givenAmount = Double.parseDouble(
                    scanner.nextLine().trim()
            );

            payment = new CashPayment(
                    customerName,
                    finalAmount,
                    givenAmount
            );

        } else {
            System.out.println("Gecersiz odeme yontemi.");
            return;
        }

        boolean successful = paymentManager.executePayment(payment);

        if (successful) {
            System.out.println("\nOdeme basarili!");
            System.out.println(payment);
        } else {
            System.out.println("Odeme gerceklestirilemedi.");
        }
    }

    // 4. Odeme gecmisi
    private void showPaymentHistory() {

        System.out.println("\n=== ODEME GECMISI ===");

        paymentHistory.printHistory();

        System.out.println(
                "Toplam tamamlanan tutar: "
                        + paymentHistory.getTotalCompletedAmount()
                        + " TL"
        );
    }

    // 5. Iade islemi
    private void refundPayment(Scanner scanner) {

        System.out.print("Iade edilecek odeme ID: ");

        String paymentId = scanner.nextLine().trim();

        if (paymentId.isEmpty()) {
            System.out.println("Odeme ID bos olamaz.");
            return;
        }

        boolean successful = paymentManager.refundPaymentById(paymentId);

        if (successful) {
            System.out.println("Iade islemi basarili.");
        } else {
            System.out.println("Iade islemi gerceklestirilemedi.");
        }
    }
}