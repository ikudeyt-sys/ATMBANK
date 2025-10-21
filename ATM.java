import java.util.Scanner;

/**
 * Banka hesabının temel işlevlerini (bakiye, para yatırma, para çekme)
 * yöneten sınıf.
 */
class BankAccount {
    private double balance; // Hesaptaki bakiye

    /**
     * Kurucu metot (Constructor)
     * @param initialBalance Hesabın başlangıç bakiyesi
     */
    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
            System.out.println("Başlangıç bakiyesi negatif olamaz. Bakiye 0 olarak ayarlandı.");
        }
    }

    /**
     * Mevcut bakiyeyi döndürür.
     * @return double Mevcut bakiye
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Hesaba para yatırma işlemi.
     * @param amount Yatırılacak tutar
     */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " TL yatırıldı. Yeni bakiye: " + balance + " TL");
        } else {
            System.out.println("Geçersiz tutar. Pozitif bir değer giriniz.");
        }
    }

    /**
     * Hesaptan para çekme işlemi.
     * @param amount Çekilecek tutar
     */
    public boolean withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println(amount + " TL çekildi. Kalan bakiye: " + balance + " TL");
                return true; // İşlem başarılı
            } else {
                System.out.println("Yetersiz bakiye. Mevcut bakiye: " + balance + " TL");
                return false; // İşlem başarısız
            }
        } else {
            System.out.println("Geçersiz tutar. Pozitif bir değer giriniz.");
            return false; // İşlem başarısız
        }
    }
}

/**
 * ATM makinesinin arayüzünü ve kullanıcı etkileşimini yöneten ana sınıf.
 */
public class ATM {
    
    private BankAccount account; // İşlem yapılacak banka hesabı
    private Scanner scanner;     // Kullanıcıdan girdi almak için

    /**
     * Kurucu metot (Constructor)
     * @param account ATM'nin ilişkilendirildiği banka hesabı
     */
    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    /**
     * ATM menüsünü gösterir ve kullanıcı seçimini alır.
     */
    public void showMenu() {
        System.out.println("\n İLKAY ATM BANK ---");
        System.out.println("1. Bakiye Sorgulama");
        System.out.println("2. Para Yatırma");
        System.out.println("3. Para Çekme");
        System.out.println("4. Çıkış");
        System.out.print("Lütfen yapmak istediğiniz işlemi seçin (1-4): ");
    }

    /**
     * ATM uygulamasını başlatan ana döngü.
     */
    public void start() {
        int choice = 0;

        // Kullanıcı 4'ü (Çıkış) seçene kadar döngü devam eder.
        while (choice != 4) {
            showMenu();
            
            // Kullanıcının sayısal bir değer girdiğinden emin ol
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Geçersiz giriş. Lütfen bir sayı girin.");
                scanner.next(); // Hatalı girişi temizle
                continue;       // Döngünün başına dön
            }

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    System.out.println("ATM'den çıkış yapılıyor. İyi günler!");
                    break;
                default:
                    System.out.println("Geçersiz seçim. Lütfen 1 ile 4 arasında bir değer girin.");
            }
        }
        scanner.close(); // Program biterken scanner'ı kapat
    }

    /**
     * Bakiye sorgulama işlemi.
     */
    private void checkBalance() {
        System.out.println("Mevcut Bakiyeniz: " + account.getBalance() + " TL");
    }

    /**
     * Para yatırma işlemi.
     */
    private void depositMoney() {
        System.out.print("Yatırmak istediğiniz tutarı girin: ");
        try {
            double amount = scanner.nextDouble();
            account.deposit(amount);
        } catch (Exception e) {
            System.out.println("Geçersiz tutar girdiniz. Lütfen sayısal bir değer girin.");
            scanner.next(); // Hatalı girişi temizle
        }
    }

    /**
     * Para çekme işlemi.
     */
    private void withdrawMoney() {
        System.out.print("Çekmek istediğiniz tutarı girin: ");
        try {
            double amount = scanner.nextDouble();
            account.withdraw(amount);
        } catch (Exception e) {
            System.out.println("Geçersiz tutar girdiniz. Lütfen sayısal bir değer girin.");
            scanner.next(); // Hatalı girişi temizle
        }
    }

    /**
     * Uygulamayı başlatan main metodu.
     */
    public static void main(String[] args) {
        // 1000 TL başlangıç bakiyesi olan bir hesap oluştur
        BankAccount userAccount = new BankAccount(1000.0);
        
        // ATM'yi bu hesapla başlat
        ATM atm = new ATM(userAccount);
        
        // ATM işlemlerini başlat
        atm.start();
    }
}