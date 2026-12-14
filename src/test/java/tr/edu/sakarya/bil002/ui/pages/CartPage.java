package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * SauceDemo alisveris sepeti icerigini goruntuleme, urun cikarma ve odemeye gecis sayfasi.
 */
public class CartPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector("[data-test='title']");
    private static final By CART_ITEM_NAMES = By.cssSelector("[data-test='inventory-item-name']");
    private static final By CHECKOUT_BUTTON = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void sayfaYuklenmesiniBekle() {
        waitUrlContains("/cart.html");
        waitVisible(PAGE_TITLE);
    }

    public boolean sayfadaMi() {
        return waitUrlContains("/cart.html")
                && "Your Cart".equals(getText(PAGE_TITLE));
    }

    public List<String> sepettekiUrunAdlari() {
        if (!isVisible(CART_ITEM_NAMES, Duration.ofSeconds(1))) {
            return Collections.emptyList();
        }
        return findAllVisible(CART_ITEM_NAMES).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void urunuSepettenCikar(String urunAdi) {
        String kartXpath = urunKartiXpath(urunAdi);
        By kartLocator = By.xpath(kartXpath);
        click(By.xpath(kartXpath + "//button[starts-with(@data-test,'remove')]"));
        waitInvisible(kartLocator);
    }

    public void odemeyeGec() {
        click(CHECKOUT_BUTTON);
    }

    private String urunKartiXpath(String urunAdi) {
        return "//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' "
                + "and normalize-space()=" + xpathLiteral(urunAdi) + "]]";
    }
}
