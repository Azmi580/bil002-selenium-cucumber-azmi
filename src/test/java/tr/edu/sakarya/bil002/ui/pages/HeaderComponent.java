package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Giris yapilmis tum sayfalarda ortak olan ust gezinme cubugu (yan menu, cikis ve sepet) bileseni.
 */
public class HeaderComponent extends BasePage {

    private static final By BURGER_MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By SIDEBAR_MENU_OPEN = By.cssSelector(".bm-menu-wrap[aria-hidden='false']");
    private static final By LOGOUT_LINK = By.id("logout_sidebar_link");
    private static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By CART_BADGE = By.cssSelector("[data-test='shopping-cart-badge']");

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    public void cikisYap() {
        click(BURGER_MENU_BUTTON);
        waitVisible(SIDEBAR_MENU_OPEN);
        click(LOGOUT_LINK);
    }

    public void sepeteGit() {
        click(CART_LINK);
    }

    public int sepetRozetSayisiniAl() {
        waitVisible(CART_LINK);
        List<WebElement> rozetler = driver.findElements(CART_BADGE);
        if (rozetler.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(getText(CART_BADGE).trim());
    }
}
