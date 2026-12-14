package tr.edu.sakarya.bil002.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import tr.edu.sakarya.bil002.ui.driver.DriverFactory;
import tr.edu.sakarya.bil002.ui.pages.BasePage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Selenium 4, Selenium Manager, Google Chrome, DriverFactory ve BasePage altyapisini
 * canli olarak dogrulayan smoke testi.
 */
class AltyapiSmokeTest {

    private static final By USERNAME_INPUT = By.id("user-name");

    @AfterEach
    void tearDown() {
        DriverFactory.quitDriver();
    }

    @Test
    void sauceDemoAcilmaliVeLoginAlaniGorunurOlmali() {
        WebDriver driver = DriverFactory.initDriver();
        driver.get(DriverFactory.getBaseUrl());

        BasePage page = new BasePage(driver);

        assertEquals("Swag Labs", page.getTitle(), "Sayfa basligi 'Swag Labs' olmalidir.");
        assertTrue(page.isVisible(USERNAME_INPUT), "Login formundaki kullanici adi alani gorunur olmalidir.");
    }
}
