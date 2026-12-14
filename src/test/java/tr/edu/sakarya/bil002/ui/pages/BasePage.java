package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

/**
 * Tum Page Object siniflari icin ortak explicit-wait tabanli temel sayfa sinifi.
 */
public abstract class BasePage {

    private static final long DEFAULT_TIMEOUT_SECONDS = 10L;

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Verilen WebDriver ve yapilandirilmis bekleme suresiyle temel sayfayi olusturur.
     *
     * @param driver aktif WebDriver ornegi
     */
    protected BasePage(WebDriver driver) {
        this.driver = Objects.requireNonNull(driver, "WebDriver null olamaz.");
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(resolveTimeoutSeconds()));
    }

    /**
     * Belirtilen locator ile eslesen elementin gorunur olmasini bekler.
     *
     * @param locator hedef element locator'i
     * @return gorunur hale gelen WebElement
     */
    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Belirtilen locator ile eslesen elementin tiklanabilir olmasini bekler.
     *
     * @param locator hedef element locator'i
     * @return tiklanabilir hale gelen WebElement
     */
    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Elementin tiklanabilir olmasini bekler ve tiklar.
     *
     * @param locator tiklanacak element locator'i
     */
    protected void click(By locator) {
        waitClickable(locator).click();
    }

    /**
     * Elementin gorunur olmasini bekler, mevcut icerigi temizler ve metin bos degilse yazar.
     * Cucumber Examples tablosundan gelebilecek null veya bos degerlere karsi guvenlidir.
     *
     * @param locator metin girilecek alan locator'i
     * @param text    yazilacak metin (null veya bos ise yalnizca temizleme yapilir)
     */
    protected void type(By locator, String text) {
        WebElement element = waitVisible(locator);
        element.clear();
        String safeText = text == null ? "" : text;
        if (!safeText.isEmpty()) {
            element.sendKeys(safeText);
        }
    }

    /**
     * Gorunur olmasini bekledigi elementin metnini dondurur.
     *
     * @param locator hedef element locator'i
     * @return elementin gorunen metni
     */
    protected String getText(By locator) {
        return waitVisible(locator).getText();
    }

    /**
     * Elementin varsayilan bekleme suresi icinde gorunur olup olmadigini kontrol eder.
     * Negatif gorunurluk kontrollerinde uzun beklememek icin {@link #isVisible(By, Duration)}
     * veya {@link #waitInvisible(By)} tercih edilmelidir.
     *
     * @param locator kontrol edilecek element locator'i
     * @return element gorunurse true, zaman asiminda false
     */
    protected boolean isVisible(By locator) {
        try {
            waitVisible(locator);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Elementin belirtilen ozel zaman asimi icinde gorunur olup olmadigini kontrol eder.
     * Kisa zaman asimli negatif gorunurluk dogrulamalari icin uygundur.
     *
     * @param locator kontrol edilecek element locator'i
     * @param timeout ozel bekleme suresi (null veya negatif olamaz)
     * @return element gorunurse true, zaman asiminda false
     */
    protected boolean isVisible(By locator, Duration timeout) {
        Objects.requireNonNull(timeout, "Bekleme suresi (timeout) null olamaz.");
        if (timeout.isNegative()) {
            throw new IllegalArgumentException("Bekleme suresi negatif olamaz: " + timeout);
        }
        try {
            new WebDriverWait(driver, timeout)
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Elementin gorunmez hale gelmesini veya DOM'dan kalkmasini bekler.
     *
     * @param locator hedef element locator'i
     * @return gorunmez oldugunda true
     */
    protected boolean waitInvisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Mevcut sayfa URL'inin verilen parcayi icermesini bekler.
     *
     * @param urlFragment URL icinde aranan parca
     * @return kosul saglandiginda true
     */
    protected boolean waitUrlContains(String urlFragment) {
        return wait.until(ExpectedConditions.urlContains(urlFragment));
    }

    /**
     * Mevcut sayfa URL'inin verilen parcayi icermesini bekler; zaman asiminda istisna yerine false dondurur.
     *
     * @param urlFragment URL icinde aranan parca
     * @return kosul saglanirsa true, zaman asiminda false
     */
    protected boolean waitUrlContainsSafe(String urlFragment) {
        try {
            return waitUrlContains(urlFragment);
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Verilen locator ile eslesen tum elementlerin gorunur olmasini bekler ve listeler.
     *
     * @param locator hedef elementlerin locator'i
     * @return gorunur WebElement listesi
     */
    protected List<WebElement> findAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Acilir listeden (select) value ozniteligine gore secim yapar.
     *
     * @param locator select elementi locator'i
     * @param value   secilecek option value degeri
     */
    protected void selectByValue(By locator, String value) {
        new Select(waitVisible(locator)).selectByValue(value);
    }

    /**
     * Acilir listeden (select) gorunen metne gore secim yapar.
     *
     * @param locator select elementi locator'i
     * @param text    secilecek option gorunen metni
     */
    protected void selectByVisibleText(By locator, String text) {
        new Select(waitVisible(locator)).selectByVisibleText(text);
    }

    /**
     * Tarayicidaki mevcut sayfa URL'ini dondurur.
     *
     * @return aktif URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Tarayicidaki mevcut sayfa basligini dondurur.
     *
     * @return sayfa basligi
     */
    public String getTitle() {
        return driver.getTitle();
    }

    /**
     * Verilen urun adina ait SauceDemo urun karti konteynerinin XPath ifadesini uretir.
     *
     * @param urunAdi hedef urun adi
     * @return urun karti XPath ifadesi
     */
    protected static String urunKartiXpath(String urunAdi) {
        return "//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' "
                + "and normalize-space()=" + xpathLiteral(urunAdi) + "]]";
    }

    /**
     * Metni XPath 1.0 string literal olarak guvenle kacislar.
     * Tek tirnak iceren metinlerde XPath sozdizimi kirilmasini onlemek icin
     * {@code concat(...)} ifadesi uretir.
     *
     * @param value XPath ifadesine gomulecek metin
     * @return guvenli XPath string literal ifadesi
     */
    protected static String xpathLiteral(String value) {
        Objects.requireNonNull(value, "XPath metin degeri null olamaz.");
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        String[] parts = value.split("'", -1);
        StringBuilder builder = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                builder.append(", \"'\", ");
            }
            builder.append("'").append(parts[i]).append("'");
        }
        builder.append(")");
        return builder.toString();
    }

    private static long resolveTimeoutSeconds() {
        String configuredTimeout = System.getProperty("timeoutSeconds");
        if (configuredTimeout == null || configuredTimeout.isBlank()) {
            return DEFAULT_TIMEOUT_SECONDS;
        }
        try {
            long parsed = Long.parseLong(configuredTimeout.trim());
            if (parsed <= 0) {
                throw new IllegalArgumentException(
                        "timeoutSeconds sifirdan buyuk olmalidir, gelen deger: " + configuredTimeout);
            }
            return parsed;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Gecersiz timeoutSeconds degeri: " + configuredTimeout, e);
        }
    }
}
