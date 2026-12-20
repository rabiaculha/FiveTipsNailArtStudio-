package payments;
//Odeme islemlerinin uymasi gereken sozlesme arayuzu
public interface Payable {
 boolean validatePayment();
 boolean processPayment();
 boolean refundPayment();
 String getPaymentStatus();
 double getPaymentAmount();
}
