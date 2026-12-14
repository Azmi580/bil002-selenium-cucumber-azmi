package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import tr.edu.sakarya.bil002.ui.driver.DriverFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Cucumber senaryo yasam dongusu hook'lari: driver baslatma, hata aninda ekran goruntusu ve temizlik.
 */
public class Hooks {

    private static final Path SCREENSHOTS_DIR = Path.of("target", "screenshots");
    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");
    private static final int MAX_NAME_LENGTH = 80;

    @Before
    public void setUp() {
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                captureFailureScreenshot(scenario);
            }
        } finally {
            DriverFactory.quitDriver();
        }
    }

    private void captureFailureScreenshot(Scenario scenario) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            if (!(driver instanceof TakesScreenshot screenshotDriver)) {
                return;
            }

            byte[] pngBytes = screenshotDriver.getScreenshotAs(OutputType.BYTES);
            String safeName = sanitizeScenarioName(scenario.getName());
            String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
            String fileName = safeName + "-" + timestamp + ".png";

            scenario.attach(pngBytes, "image/png", fileName);

            Files.createDirectories(SCREENSHOTS_DIR);
            Files.write(SCREENSHOTS_DIR.resolve(fileName), pngBytes);
        } catch (IOException | RuntimeException e) {
            System.err.println("Hata ekran goruntusu kaydedilemedi: " + e.getMessage());
        }
    }

    private String sanitizeScenarioName(String rawName) {
        if (rawName == null || rawName.isBlank()) {
            return "scenario";
        }
        String sanitized = rawName
                .replaceAll("[^a-zA-Z0-9-_]+", "-")
                .replaceAll("-{2,}", "-")
                .replaceAll("^-|-$", "");
        if (sanitized.isEmpty()) {
            return "scenario";
        }
        return sanitized.length() > MAX_NAME_LENGTH
                ? sanitized.substring(0, MAX_NAME_LENGTH)
                : sanitized;
    }
}
