# BIL 002 — Selenium 4 + Cucumber-JVM + JUnit 5 UI Test Otomasyon Projesi

[![UI Test CI](https://github.com/Azmi580/bil002-selenium-cucumber-azmi/actions/workflows/ci.yml/badge.svg)](https://github.com/Azmi580/bil002-selenium-cucumber-azmi/actions/workflows/ci.yml)

BIL 002 Dönem Projesi Kısım 2 kapsamında **SauceDemo** web uygulaması için **Selenium 4**, **Cucumber-JVM (BDD / Gherkin)**, **JUnit 5 Platform Suite** ve **Page Object Model (POM)** mimarisiyle geliştirilmiş uçtan uca (E2E) UI test otomasyon projesi.

---

## 1. Seçilen Uygulama ve Seçim Gerekçesi

- **Hedef Uygulama:** [SauceDemo (Swag Labs)](https://www.saucedemo.com)
- **Seçim Gerekçesi:**
  - Test otomasyonu amacıyla hazırlanmış kararlı bir e-ticaret demo uygulamasıdır; CAPTCHA, 2FA, e-posta doğrulaması veya gerçek ödeme geçidi gibi otomasyonu kıran engeller içermez.
  - Farklı kullanıcı rollerini test etmeye uygun sabit demo hesapları sunar (`standard_user`, `locked_out_user` — ortak şifre: `secret_sauce`).
  - Giriş/çıkış, katalog sıralama, sepete çoklu ürün ekleme/çıkarma, teslimat formu doğrulama, vergi dahil tutar hesaplama ve sipariş onayı/iptali gibi çoklu sayfa içeren gerçekçi bir E2E alışveriş akışını kapsar.
  - Kararlı `data-test` ve `id` öznitelikleri sayesinde kırılgan olmayan, sürdürülebilir seçiciler (locators) yazılmasına olanak tanır.

---

## 2. Test Edilen Akışlar ve Senaryo Tablosu

Projede **3 `.feature` dosyası** altında toplam **18 yürütülebilir senaryo** yer alır: **8 tekil `Scenario`** ve **3 `Scenario Outline` (toplam 10 `Examples` satırı)**. Dağılım **10 pozitif/alternatif akış** ve **8 negatif/hata doğrulama** senaryosundan oluşur.

| Feature Dosyası | Özellik (Feature) | Senaryo / Outline | Tür | Çalıştırma Sayısı |
| :--- | :--- | :--- | :--- | :---: |
| `giris.feature` | Kullanıcı Girişi ve Oturum Yönetimi | Geçerli kullanıcı bilgileri ile başarılı giriş | Pozitif (`Scenario`) | 1 |
| `giris.feature` | Kullanıcı Girişi ve Oturum Yönetimi | Giriş yapan kullanıcı yan menüden oturumu kapatabilmeli | Pozitif (`Scenario`) | 1 |
| `giris.feature` | Kullanıcı Girişi ve Oturum Yönetimi | Geçersiz veya eksik bilgilerle giriş reddedilir (`locked_out_user`, yanlış şifre, boş kullanıcı adı, boş şifre) | Negatif (`Scenario Outline` — 4 `Examples`) | 4 |
| `giris.feature` | Kullanıcı Girişi ve Oturum Yönetimi | Hata mesajı kapatma düğmesi uyarı kutusunu gizlemeli | Negatif / UI (`Scenario`) | 1 |
| `urun_ve_sepet.feature` | Ürün Sıralama ve Sepet Yönetimi | Ürünler fiyata göre artan sırada listelenebilmeli | Pozitif (`Scenario`) | 1 |
| `urun_ve_sepet.feature` | Ürün Sıralama ve Sepet Yönetimi | Sıralama seçeneğine göre ilk ürün doğru gelmelidir (`Name A-Z`, `Name Z-A`, `Price high-low`) | Pozitif (`Scenario Outline` — 3 `Examples`) | 3 |
| `urun_ve_sepet.feature` | Ürün Sıralama ve Sepet Yönetimi | Birden fazla ürün sepete eklendiğinde rozet ve sepet içeriği güncellenmeli | Pozitif (`Scenario`) | 1 |
| `urun_ve_sepet.feature` | Ürün Sıralama ve Sepet Yönetimi | Sepetten ürün çıkarıldığında liste ve rozet güncellenmeli | Pozitif (`Scenario`) | 1 |
| `odeme.feature` | Ödeme Akışı ve Sipariş Doğrulaması | İki ürünle uçtan uca sipariş tamamlanmalı ve vergi dahil toplam tutar doğru hesaplanmalı | Pozitif (`Scenario`) | 1 |
| `odeme.feature` | Ödeme Akışı ve Sipariş Doğrulaması | Ödeme bilgi formunda zorunlu alanlar boş bırakıldığında hata verilmeli (boş ad, boş soyad, boş posta kodu) | Negatif (`Scenario Outline` — 3 `Examples`) | 3 |
| `odeme.feature` | Ödeme Akışı ve Sipariş Doğrulaması | Ödeme özeti ekranında iptal edilince ürünler sayfasına dönülmeli ve sepet korunmalı | Pozitif / Alternatif (`Scenario`) | 1 |
| **Toplam** | **3 Feature** | **8 `Scenario` + 3 `Scenario Outline` (10 `Examples` satırı)** | **10 Pozitif/Alternatif · 8 Negatif** | **18** |

---

## 3. Page Object Model (POM) Mimarisi

Step definition sınıfları (`stepdefs/`) hiçbir ham Selenium locator (`By.*`) veya `WebDriverWait` içermez; tüm etkileşimler `pages/` altındaki Page Object sınıfları üzerinden yürütülür.

| Sınıf | Tür | Sorumluluk |
| :--- | :--- | :--- |
| `BasePage` | Soyut temel sınıf (`abstract`) | Ortak `protected` explicit-wait etkileşim metotları (`waitVisible`, `waitClickable`, `click`, `type`, `getText`, `isVisible`, `waitInvisible`, `waitUrlContains`, `waitUrlContainsSafe`, `findAllVisible`, `selectByValue`, `selectByVisibleText`), güvenli `xpathLiteral` kaçışlama ve ortak `urunKartiXpath` üretici. |
| `LoginPage` | Sayfa nesnesi | Giriş sayfasını açma, kullanıcı adı/şifre ile oturum açma, hata mesajını okuma/kapatma ve giriş formu görünürlüğünü doğrulama. |
| `InventoryPage` | Sayfa nesnesi | Envanter sayfası doğrulaması (`Products`), ürünleri sıralama (aktif seçenek etiketi doğrulamalı), ürün ad/fiyat listelerini okuma ve isme göre sepete ürün ekleme. |
| `CartPage` | Sayfa nesnesi | Sepet sayfası yüklenme ve başlık doğrulaması (`Your Cart`), sepetteki ürünleri listeleme, ürünü sepetten çıkarma ve ödeme adımına geçiş. |
| `CheckoutPage` | Sayfa nesnesi | Ödeme adım 1 teslimat formu doldurma/hata okuma, adım 2 sipariş özeti tutarlarını (`BigDecimal` ile ara toplam, vergi, genel toplam) okuma, siparişi tamamlama (`checkout-complete`) veya iptal etme. |
| `HeaderComponent` | Ortak bileşen | Giriş yapılmış tüm sayfalarda ortak üst çubuk: yan menüyü açıp güvenli oturum kapatma, sepete gitme ve sepet rozet sayısını okuma. |

---

## 4. Bekleme (Wait) Stratejisi

- **Implicit wait kapalı:** `DriverFactory.initDriver()` içinde `driver.manage().timeouts().implicitlyWait(Duration.ZERO)` ayarlanır; implicit ve explicit wait karışımından doğan öngörülemez gecikmeler engellenir.
- **Yalnızca Explicit Wait:** Tüm etkileşimler `BasePage` içindeki `WebDriverWait` + `ExpectedConditions` (görünürlük, tıklanabilirlik, görünmezlik, URL kontrolü, aktif sıralama metni vb.) ile senkronize edilir. Varsayılan süre `10` saniyedir ve `-DtimeoutSeconds` ile değiştirilebilir.
- **`Thread.sleep` yoktur:** Proje genelinde hiçbir sabit bekleme (`Thread.sleep`) kullanılmaz.

---

## 5. Güncel Proje Yapısı

```text
├── pom.xml
├── README.md
├── .github/
│   └── workflows/
│       └── ci.yml                                    # GitHub Actions CI iş akışı
├── docs/
│   └── cucumber.html                                 # Son başarılı koşumun Cucumber HTML raporu
└── src/test/
    ├── java/tr/edu/sakarya/bil002/ui/
    │   ├── driver/
    │   │   └── DriverFactory.java                    # ThreadLocal tabanlı ChromeDriver yönetimi
    │   ├── pages/
    │   │   ├── BasePage.java                         # Soyut explicit-wait temel POM sınıfı
    │   │   ├── LoginPage.java                        # Giriş sayfası POM sınıfı
    │   │   ├── InventoryPage.java                    # Ürün katalogu ve sıralama POM sınıfı
    │   │   ├── CartPage.java                         # Sepet POM sınıfı
    │   │   ├── CheckoutPage.java                     # Ödeme ve sipariş özeti POM sınıfı
    │   │   └── HeaderComponent.java                  # Üst çubuk, yan menü ve sepet rozeti bileşeni
    │   ├── runner/
    │   │   └── CucumberTestRunner.java               # JUnit 5 Platform Suite Cucumber koşucusu
    │   └── stepdefs/
    │       ├── Hooks.java                            # @Before/@After yaşam döngüsü ve hata ekran görüntüsü
    │       ├── GirisAdimlari.java                    # Giriş/çıkış senaryo adımları
    │       ├── UrunVeSepetAdimlari.java              # Sıralama ve sepet senaryo adımları
    │       └── OdemeAdimlari.java                    # Ödeme ve sipariş doğrulama adımları
    └── resources/
        ├── features/
        │   ├── giris.feature                         # Giriş ve oturum senaryoları (7 senaryo)
        │   ├── urun_ve_sepet.feature                 # Sıralama ve sepet senaryoları (6 senaryo)
        │   └── odeme.feature                         # Ödeme ve sipariş senaryoları (5 senaryo)
        ├── junit-platform.properties                 # Cucumber rapor ve adlandırma yapılandırması
        └── logging.properties                        # Selenium CDP uyarı gürültüsünü bastıran JUL ayarı
```

---

## 6. Kurulum ve Çalıştırma

### Gereksinimler

- **Java 17** (JDK 17)
- **Apache Maven 3.6.3+**
- **Google Chrome** (ChromeDriver eşleştirme ve indirme işlemi Selenium 4 **Selenium Manager** tarafından otomatik yönetilir)

### Testleri Çalıştırma

Varsayılan mod **`headless=true`** olarak yapılandırılmıştır; bu sayede terminal, WSL ve CI ortamlarında doğrudan çalışır:

```bash
mvn test
```

Tarayıcı penceresini izleyerek yerel çalıştırmak için:

```bash
mvn test -Dheadless=false
```

Özel hedef URL veya explicit wait süresi ile çalıştırmak için:

```bash
mvn test -DbaseUrl=https://www.saucedemo.com -DtimeoutSeconds=15
```

---

## 7. Raporlar, Ekran Görüntüleri ve CI

- **Cucumber HTML Raporu:** Her koşumda `target/cucumber-reports/cucumber.html` konumunda üretilir. Ayrıca son tam başarılı koşumun örnek raporu repoda [`docs/cucumber.html`](docs/cucumber.html) olarak yer alır.
- **Cucumber JSON Raporu:** `target/cucumber-reports/cucumber.json`
- **Başarısız Senaryo Ekran Görüntüleri:** `Hooks.@After` içinde herhangi bir senaryo başarısız olduğunda (`scenario.isFailed()`) tarayıcıdan PNG ekran görüntüsü alınır, hem `target/screenshots/` dizinine kaydedilir hem de `scenario.attach(...)` ile doğrudan Cucumber HTML raporuna gömülür.
- **GitHub Actions CI (`.github/workflows/ci.yml`):** Her `push`, `pull_request` ve manuel `workflow_dispatch` tetiklemesinde `ubuntu-latest` üzerinde Java 17 ve yerleşik Google Chrome (+ Selenium Manager) ile `mvn -B test` çalıştırılır; oluşan `target/cucumber-reports` ve `target/screenshots` dosyaları build artifact olarak yüklenir.
