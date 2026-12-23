
package inventory;

import java.util.Scanner;

public class InventoryMenu {

    private InventoryManager manager;
    private Scanner scanner;

    public InventoryMenu(InventoryManager manager, Scanner scanner) {
        this.manager = manager;
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            System.out.println("\n===== STOK YÖNETİMİ =====");
            System.out.println("1. Ürünleri Listele");
            System.out.println("2. Yeni Ürün Ekle");
            System.out.println("3. Stok Artır / Azalt");
            System.out.println("4. Kritik Stokları Kontrol Et");
            System.out.println("5. Stok Hareketlerini Listele");
            System.out.println("6. Ürün Sil");
            System.out.println("0. Ana Menüye Dön");
            System.out.print("Lütfen yapmak istediğiniz işlemi seçin (0-6): ");

            try {
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("Boş seçim yaptınız. Lütfen 0-6 arasında bir seçenek girin.");
                    continue;
                }

                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        manager.listProducts();
                        break;

                    case 2:
                        addProduct();
                        break;

                    case 3:
                        System.out.print("Stok işlemi yapılacak ürünün ID değerini girin: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        System.out.print("Stok değişim miktarını girin (+ artırma / - azaltma): ");
                        int amount = Integer.parseInt(scanner.nextLine().trim());

                        manager.updateStock(id, amount);
                        System.out.println("Stok miktarı başarıyla güncellendi.");
                        break;

                    case 4:
                        System.out.println("\n===== KRİTİK STOK KONTROLÜ =====");
                        manager.checkStockLevel();
                        System.out.println("Kritik stok kontrolü tamamlandı.");
                        break;

                    case 5:
                        System.out.println("\n===== STOK HAREKETLERİ =====");
                        manager.listTransactions();
                        break;

                    case 6:
                        System.out.print("Silmek istediğiniz ürünün ID değerini girin: ");
                        int productId = Integer.parseInt(scanner.nextLine().trim());

                        manager.removeProduct(productId);
                        System.out.println("Ürün stok listesinden başarıyla silindi.");
                        break;

                    case 0:
                        System.out.println("Ana menüye dönülüyor...");
                        return;

                    default:
                        System.out.println("Geçersiz seçim! Lütfen 0-6 arasında bir sayı girin.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Hatalı giriş! Lütfen sayı formatında bir değer girin.");
            } catch (IllegalArgumentException e) {
                System.out.println("İşlem gerçekleştirilemedi: " + e.getMessage());
            }
        }
    }

    private void addProduct() {

        System.out.println("\n===== YENİ ÜRÜN EKLEME =====");
        System.out.println("1. Oje");
        System.out.println("2. Jel");
        System.out.println("3. Törpü");
        System.out.print("Eklemek istediğiniz ürün türünü seçin (1-3): ");

        int type = Integer.parseInt(scanner.nextLine().trim());

        if (type < 1 || type > 3) {
            System.out.println("Geçersiz ürün türü! Lütfen 1, 2 veya 3 seçin.");
            return;
        }

        System.out.print("Ürün ID değerini girin: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Ürün adını girin: ");
        String name = scanner.nextLine().trim();

        System.out.print("Birim fiyatını girin: ");
        double price = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Mevcut stok miktarını girin: ");
        int stock = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Kritik stok seviyesini girin: ");
        int criticalStock = Integer.parseInt(scanner.nextLine().trim());

        Product product;

        switch (type) {

            case 1:
                System.out.print("Ürünün rengini girin: ");
                String color = scanner.nextLine();

                System.out.print("Ürünün markasını girin: ");
                String brand = scanner.nextLine();

                product = new NailPolish(
                        id, name, price, stock,
                        criticalStock, color, brand
                );
                break;

            case 2:
                System.out.print("Ürünün gramajını girin: ");
                int weight = Integer.parseInt(scanner.nextLine().trim());

                System.out.print("Ürünün kullanım alanını girin: ");
                String usageArea = scanner.nextLine();

                product = new GelProduct(
                        id, name, price, stock,
                        criticalStock, weight, usageArea
                );
                break;

            case 3:
                System.out.print("Törpünün aşındırma derecesini girin: ");
                int gritLevel = Integer.parseInt(scanner.nextLine().trim());

                System.out.print("Törpünün türünü girin: ");
                String fileType = scanner.nextLine();

                product = new NailFile(
                        id, name, price, stock,
                        criticalStock, gritLevel, fileType
                );
                break;

            default:
                return;
        }

        manager.addProduct(product);

        System.out.println("Ürün başarıyla stok sistemine eklendi!");
        System.out.println("Eklenen ürün: " + product.getProductName());
    }
}
