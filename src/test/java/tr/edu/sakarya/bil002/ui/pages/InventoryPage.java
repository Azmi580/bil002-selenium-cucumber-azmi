package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector("[data-test='title']");
    private static final By BURGER_MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK = By.id("logout_sidebar_link");
    private static final By SORT_DROPDOWN = By.cssSelector("[data-test='product-sort-container']");
    private static final By ITEM_NAMES = By.cssSelector("[data-test='inventory-item-name']");
    private static final By ITEM_PRICES = By.cssSelector("[data-test='inventory-item-price']");
    private static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By CART_BADGE = By.cssSelector("[data-test='shopping-cart-badge']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean sayfadaMi() {
        return waitUrlContains("/inventory.html")
                && "Products".equals(getText(PAGE_TITLE));
    }

    public void cikisYap() {
        click(BURGER_MENU_BUTTON);
        click(LOGOUT_LINK);
    }

    public void sirala(String secenekMetni) {
        selectByVisibleText(SORT_DROPDOWN, secenekMetni);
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
        click(urunButonuLocator(urunAdi));
    }

    public int sepetRozetSayisiniAl() {
        if (!isVisible(CART_BADGE, Duration.ofSeconds(1))) {
            return 0;
        }
        return Integer.parseInt(getText(CART_BADGE).trim());
    }

    public void sepeteGit() {
        click(CART_LINK);
    }

    private By urunButonuLocator(String urunAdi) {
        return By.xpath(
                "//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' "
                        + "and normalize-space()='" + urunAdi + "']]//button"
        );
    }
}