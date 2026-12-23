# NailArtStudio
Java OOP Nail Art Studio Management System


## Çalıştırma ve kayıtlar

`main.Main` sınıfını çalıştırın. Müşteri menüsünde kayıt ve giriş,
randevu, hizmet seçimi ve yorum işlemleri bulunur. Ana menüde 3 ile
randevuları onaylayabilir, tamamlayabilir veya iptal edebilirsiniz.

Müşteriler, randevular, yorumlar, personel ve hizmetler çalışma
dizinindeki `data/nailart-studio.bin` dosyasına kaydedilir. Şifreler
salt ve PBKDF2 ile özetlenir. Dosya kişisel bilgiler içerir, bu yüzden
Git'e eklenmez. Dosyayı yedekleyin ve erişimini sınırlayın.
Stok verileri bu kayıt dosyasına dahil değildir.
