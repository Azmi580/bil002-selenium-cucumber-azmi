package tr.edu.sakarya.bil002.ui.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * ThreadLocal tabanli, thread-safe WebDriver yasam dongusu yoneticisi.
 */
public final class DriverFactory {

    private static final String DEFAULT_BASE_URL = "https://www.saucedemo.com";
    private static final Duration PAGE_LOAD_TIMEOUT = Duration.ofSeconds(30);
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
        // Utility sinifi - dogrudan orneklenmez.
    }

    /**
     * Mevcut thread icin yeni bir ChromeDriver ornegi baslatir.
     * Onceden acik kalmis bir oturum varsa once kapatir.
     *
     * @return baslatilan WebDriver ornegi
     */
    public static WebDriver initDriver() {
        if (DRIVER.get() != null) {
            quitDriver();
        }

        ChromeOptions options = createChromeOptions();
        WebDriver driver = new ChromeDriver(options);
        DRIVER.set(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(PAGE_LOAD_TIMEOUT);

        return driver;
    }

    /**
     * Mevcut thread'e bagli aktif WebDriver ornegini dondurur.
     *
     * @return aktif WebDriver
     * @throws IllegalStateException initDriver() cagrilmadan erisilirse firlatilir
     */
    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException(
                    "Bu thread icin baslatilmis bir WebDriver bulunamadi. Once DriverFactory.initDriver() cagirin.");
        }
        return driver;
    }

    /**
     * Aktif WebDriver oturumunu kapatir ve ThreadLocal kaydini guvenle temizler.
     */
    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        try {
            if (driver != null) {
                driver.quit();
            }
        } finally {
            DRIVER.remove();
        }
    }

    /**
     * Testlerin hedef taban URL'ini dondurur (-DbaseUrl ile ezilebilir).
     *
     * @return taban URL
     */
    public static String getBaseUrl() {
        String configuredUrl = System.getProperty("baseUrl");
        if (configuredUrl == null || configuredUrl.isBlank()) {
            return DEFAULT_BASE_URL;
        }
        return configuredUrl.trim();
    }

    private static ChromeOptions createChromeOptions() {
        ChromeOptions options = new ChromeOptions();

        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        if (headless) {
            options.addArguments(
                    "--headless=new",
                    "--window-size=1920,1080",
                    "--no-sandbox",
                    "--disable-dev-shm-usage",
                    "--disable-gpu"
            );
        } else {
            options.addArguments("--start-maximized");
        }

        options.addArguments("--incognito");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        return options;
    }
}
