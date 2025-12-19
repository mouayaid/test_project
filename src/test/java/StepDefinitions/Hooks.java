package StepDefinitions;

import base.TestBase;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import ExtentReport.ExtentManager;

public class Hooks {
    private static ExtentReports extentReport = ExtentManager.getInstance();
    public static ExtentTest _scenario;
    private static boolean isShutdownHookRegistered = false;

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("\n========== BEFORE SCENARIO: " + scenario.getName() + " ==========");

        // Register shutdown hook only once
        if (!isShutdownHookRegistered) {
            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("\n========== SHUTDOWN HOOK EXECUTING ==========");
                if (extentReport != null) {
                    extentReport.flush();
                }
            }));
            isShutdownHookRegistered = true;
        }

        // Initialize WebDriver before each scenario
        TestBase.setUp();
        _scenario = extentReport.createTest(scenario.getName());
        System.out.println("Driver setup complete");
    }

    @After
    public void afterScenario(Scenario scenario) {
        System.out.println("\n========== AFTER SCENARIO: " + scenario.getName() + " ==========");

        try {
            if (scenario.isFailed()) {
                String screenshotPath = TestBase.captureScreenshot(scenario.getName());
                if (!screenshotPath.isEmpty()) {
                    _scenario.fail("Scenario Failed",
                            MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
                } else {
                    _scenario.fail("Scenario Failed: Screenshot not captured");
                }
            } else {
                _scenario.pass("Scenario Passed");
            }
        } catch (Exception e) {
            System.out.println("Error in afterScenario: " + e.getMessage());
        }

        // Close browser after each scenario to ensure clean state
        System.out.println("Closing browser after scenario");
        TestBase.tearDown();
    }
}