package base;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.WaitHelper;

public class TestBase {

    private static WebDriver driver;
    private static WaitHelper waitHelper;

    public static void setUp() {
        if (driver == null) {
            System.out.println("========== SETTING UP DRIVER ==========");
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.default_content_setting_values.notifications", 2);
            prefs.put("autofill.profile_enabled", false);
            options.setExperimentalOption("prefs", prefs);

            options.addArguments("--disable-notifications");
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-infobars");
            options.addArguments("--no-first-run");
            options.addArguments("--no-default-browser-check");
            options.addArguments("--incognito");

            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            options.setExperimentalOption("useAutomationExtension", false);

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();

            // Réduire l'implicit wait - on utilisera explicit waits
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

            waitHelper = new WaitHelper(driver);
            System.out.println("Driver initialized with WaitHelper");
        }
    }

    public static void tearDown() {
        System.out.println("========== TEAR DOWN CALLED ==========");
        if (driver != null) {
            try {
                System.out.println("Quitting driver...");
                driver.quit();
                System.out.println("Driver quit successfully");
            } catch (Exception e) {
                System.out.println("Error closing driver: " + e.getMessage());
            } finally {
                driver = null;
                waitHelper = null;
            }
        }
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            setUp();
        }
        return driver;
    }

    public static WaitHelper getWaitHelper() {
        if (waitHelper == null) {
            setUp();
        }
        return waitHelper;
    }

    public static String captureScreenshot(String scenarioName) {
        try {
            TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
            File screenshotFile = screenshotDriver.getScreenshotAs(OutputType.FILE);

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd-HHmmss");
            String timestamp = dateFormat.format(new Date());

            File screenshotDir = new File("target/screenshots");
            if (!screenshotDir.exists()) {
                screenshotDir.mkdirs();
            }

            String filePath = "target/screenshots/" + scenarioName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";

            File destFile = new File(filePath);
            FileUtils.copyFile(screenshotFile, destFile);

            System.out.println("Screenshot saved to: " + destFile.getAbsolutePath());
            return destFile.getAbsolutePath();
        } catch (Exception e) {
            System.out.println("Error capturing screenshot: " + e.getMessage());
            e.printStackTrace();
            return "";
        }
    }
}