# BIL 002 — Selenium 4 + Cucumber-JVM + JUnit 5 UI Test Altyapısı

BIL 002 Dönem Projesi Kısım 2 için Page Object Model (POM) tabanlı UI test otomasyon altyapısı.

## Gereksinimler

- Java 17
- Apache Maven 3.6.3+
- Google Chrome (sürücü yönetimi Selenium Manager tarafından otomatik yapılır)

## Proje Yapısı

```text
├── pom.xml
├── .github/workflows/ci.yml
└── src/test/
    ├── java/tr/edu/sakarya/bil002/ui/
    │   ├── AltyapiSmokeTest.java          # Canlı altyapı doğrulama testi
    │   ├── driver/DriverFactory.java      # ThreadLocal tabanlı WebDriver yönetimi
    │   ├── pages/BasePage.java            # Explicit wait tabanlı temel POM sınıfı
    │   ├── runner/CucumberTestRunner.java # JUnit 5 Platform Suite Cucumber koşucusu
    │   └── stepdefs/Hooks.java            # @Before/@After ve hata ekran görüntüsü hook'ları
    └── resources/
        ├── features/                      # Cucumber .feature dosyaları
        └── junit-platform.properties      # Cucumber rapor ve adlandırma ayarları
```

## Çalıştırma

Headless modda (CI ve terminal ortamları için):

```bash
mvn test -Dheadless=true
```

Tarayıcı penceresiyle yerel çalıştırma:

```bash
mvn test
```

Özel hedef URL veya bekleme süresi ile çalıştırma:

```bash
mvn test -Dheadless=true -DbaseUrl=https://www.saucedemo.com -DtimeoutSeconds=15
```

## Raporlar ve Ekran Görüntüleri

- Cucumber HTML raporu: `target/cucumber-reports/cucumber.html`
- Cucumber JSON raporu: `target/cucumber-reports/cucumber.json`
- Başarısız senaryo ekran görüntüleri: `target/screenshots/`
