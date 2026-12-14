package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

/**
 * SauceDemo urun katalogu (envanter) listeleme, siralama ve sepete ekleme sayfasi.
 */
public class InventoryPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector("[data-test='title']");
    private static final By SORT_DROPDOWN = By.cssSelector("[data-test='product-sort-container']");
    private static final By ACTIVE_SORT_OPTION = By.cssSelector("[data-test='active-option']");
    private static final By ITEM_NAMES = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ITEM_PRICES = By.cssSelector("[data-test='inventory-item-price']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean sayfadaMi() {
        return waitUrlContainsSafe("/inventory.html")
                && isVisible(PAGE_TITLE)
                && "Products".equals(getText(PAGE_TITLE));
    }

    public void sirala(String secenekMetni) {
        selectByVisibleText(SORT_DROPDOWN, secenekMetni);
        wait.until(ExpectedConditions.textToBe(ACTIVE_SORT_OPTION, secenekMetni));
    }

    public List<String> urunAdlariniAl() {
        return findAllVisible(ITEM_NAMES).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> urunFiyatlariniAl() {
        return findAllVisible(ITEM_PRICES).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "").trim()))
                .collect(Collectors.toList());
    }

    public void urunuSepeteEkle(String urunAdi) {
        String kartXpath = urunKartiXpath(urunAdi);
        click(By.xpath(kartXpath + "//button[starts-with(@data-test,'add-to-cart')]"));
        waitVisible(By.xpath(kartXpath + "//button[starts-with(@data-test,'remove')]"));
    }
}
