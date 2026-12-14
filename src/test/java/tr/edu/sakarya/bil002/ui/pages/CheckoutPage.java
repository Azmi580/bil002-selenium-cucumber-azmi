package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.math.BigDecimal;

/**
 * Odeme adimlari (bilgi formu, siparis ozeti ve onay ekrani) Page Object sinifi.
 */
public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME_INPUT = By.id("first-name");
    private static final By LAST_NAME_INPUT = By.id("last-name");
    private static final By POSTAL_CODE_INPUT = By.id("postal-code");
    private static final By CONTINUE_BUTTON = By.id("continue");
    private static final By CANCEL_BUTTON = By.id("cancel");
    private static final By FINISH_BUTTON = By.id("finish");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
    private static final By SUBTOTAL_LABEL = By.cssSelector("[data-test='subtotal-label']");
    private static final By TAX_LABEL = By.cssSelector("[data-test='tax-label']");
    private static final By TOTAL_LABEL = By.cssSelector("[data-test='total-label']");
    private static final By COMPLETE_HEADER = By.cssSelector("[data-test='complete-header']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void bilgiFormuYuklenmesiniBekle() {
        waitUrlContains("/checkout-step-one.html");
        waitVisible(FIRST_NAME_INPUT);
    }

    public void teslimatBilgileriniGirVeDevamEt(String ad, String soyad, String postaKodu) {
        type(FIRST_NAME_INPUT, ad);
        type(LAST_NAME_INPUT, soyad);
        type(POSTAL_CODE_INPUT, postaKodu);
        click(CONTINUE_BUTTON);
    }

    public String hataMesajiniAl() {
        return getText(ERROR_MESSAGE);
    }

    public void ozetSayfasiniBekle() {
        waitUrlContains("/checkout-step-two.html");
        waitVisible(FINISH_BUTTON);
    }

    public BigDecimal araToplamiAl() {
        return tutarOku(SUBTOTAL_LABEL);
    }

    public BigDecimal vergiyiAl() {
        return tutarOku(TAX_LABEL);
    }

    public BigDecimal genelToplamiAl() {
        return tutarOku(TOTAL_LABEL);
    }

    public void siparisiTamamla() {
        click(FINISH_BUTTON);
        waitUrlContains("/checkout-complete.html");
    }

    public void iptalEt() {
        click(CANCEL_BUTTON);
    }

    public String siparisOnayBasliginiAl() {
        return getText(COMPLETE_HEADER);
    }

    private BigDecimal tutarOku(By locator) {
        String metin = getText(locator);
        int dolarIndex = metin.indexOf('$');
        if (dolarIndex < 0) {
            throw new IllegalStateException("Tutar icinde '$' bulunamadi: " + metin);
        }
        return new BigDecimal(metin.substring(dolarIndex + 1).trim());
    }
}