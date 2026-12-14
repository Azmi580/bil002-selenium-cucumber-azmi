package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import tr.edu.sakarya.bil002.ui.driver.DriverFactory;

/**
 * SauceDemo kullanici giris sayfasini temsil eden Page Object sinifi.
 */
public class LoginPage extends BasePage {

    private static final By USERNAME_INPUT = By.id("user-name");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
    private static final By ERROR_CLOSE_BUTTON = By.cssSelector("[data-test='error-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void ac() {
        driver.get(DriverFactory.getBaseUrl());
        waitVisible(USERNAME_INPUT);
    }

    public void girisYap(String kullaniciAdi, String sifre) {
        type(USERNAME_INPUT, kullaniciAdi);
        type(PASSWORD_INPUT, sifre);
        click(LOGIN_BUTTON);
    }

    public String hataMesajiniAl() {
        return getText(ERROR_MESSAGE);
    }

    public void hataMesajiniKapat() {
        click(ERROR_CLOSE_BUTTON);
        waitInvisible(ERROR_MESSAGE);
    }

    public boolean hataMesajiKapandiMi() {
        try {
            return waitInvisible(ERROR_MESSAGE);
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean girisFormuGorunurMu() {
        return isVisible(USERNAME_INPUT) && isVisible(LOGIN_BUTTON);
    }
}
