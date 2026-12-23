package payments;

//Kart ile yapilan odemeleri temsil eden sinif
public class CardPayment extends Payment {
 private String cardNumber;
 private String cardHolder;

 public CardPayment(String customerName, double amount, String cardNumber, String cardHolder) {
     super(customerName, amount);
     this.cardNumber = cardNumber;
     this.cardHolder = cardHolder;
     this.status = "BEKLIYOR";

 // Kurucu icinde kart numarasi 16 haneli degilse hata firlatir
     if (!isCardNumberValidFormat()) {
         throw new IllegalArgumentException("Kart numarasi 16 haneli olmalidir.");
     }
 }

 // Temizlenmis kart numarasini 16 haneli rakam olup olmadigini kontrol eder
 public boolean isCardNumberValidFormat() {
     if (cardNumber == null) {
         return false;
     }
     String cleaned =getCleanedCardNumber();
     return cleaned.matches("\\d{16}");
 }

 // Kart numarasinin son 4 hanesini acikta birakip basini maskeler
 private String getMaskedCardNumber() {
     String cleaned = getCleanedCardNumber();
     if (cleaned.length() < 4) {
         return "****";
     }
     String lastFour = cleaned.substring(cleaned.length() - 4);
     return "**** **** **** " + lastFour;
 }

 // Kart numarasindaki bosluklari temizleyip sade halini dondurur
 private String getCleanedCardNumber() {
     if (cardNumber == null) {
         return "";
     }
     return cardNumber.replaceAll("\\s+", "");
 }

 // Kart sahibi bilgisini dondurur
 public String getCardHolder() {
     return cardHolder;
 }

 // Odeme tutarinin sifirdan buyuk olup olmadigini kontrol eder
 public boolean hasValidAmount() {
     return getPaymentAmount() > 0;
 }

 // Odeme yontemi adini dondurur
 @Override
 public String getPaymentMethodName() {
     return "Kredi/Banka Karti";
 }

 // Odeme bilgilerinin ve kart formatinin gecerli olup olmadigini kontrol eder
 @Override
 public boolean validatePayment() {
     return isCardNumberValidFormat() && hasValidAmount();
 }

//Kart odemesini isler; gecerli degilse hata firlatir
 @Override
 public boolean processPayment() {
     if (!validatePayment()) {
         throw new IllegalArgumentException("Gecersiz kart numarasi veya tutar ile odeme yapilamaz.");
     }
     assignPaymentId();
     this.status = "TAMAMLANDI";
     System.out.println(getPaymentMethodName() +" yontemi ile "+ getPaymentAmount() + " TL odeme tamamlandi (Kart Sahibi: " + cardHolder + " | Kart: " + getMaskedCardNumber() + ")");
     return true;
 } 
}
