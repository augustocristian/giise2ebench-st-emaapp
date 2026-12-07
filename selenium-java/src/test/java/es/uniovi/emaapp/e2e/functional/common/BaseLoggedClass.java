package es.uniovi.emaapp.e2e.functional.common;

import es.uniovi.emaapp.e2e.functional.utils.Waiter;
import giis.selema.framework.junit5.LifecycleJunit5;
import giis.selema.manager.SeleManager;
import giis.selema.manager.SelemaConfig;
import giis.selema.services.browser.DynamicGridBrowserService;
import giis.selema.services.impl.WatermarkService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

/** Base class for the browser tests: Selema/Chrome lifecycle per class and the base URL of the client. */
@ExtendWith(LifecycleJunit5.class)
public class BaseLoggedClass {

    protected static final Logger log = LoggerFactory.getLogger(BaseLoggedClass.class);

    private static final SeleManager seleManager = new SeleManager(new SelemaConfig()
            .setReportSubdir("target/containerlogs/"
                    + (System.getProperty("TJOB_NAME") == null ? "" : System.getProperty("TJOB_NAME")))
            .setName(System.getProperty("TJOB_NAME") == null ? "locallogs" : System.getProperty("TJOB_NAME")))
            .setManageAtClass();

    /** Base URL of the client, without trailing slash: SUT_URL (property or env var) > FRONTEND_URL. */
    protected static String sutUrl;
    protected static Properties properties;

    protected WebDriver driver;
    protected Waiter waiter;

    @BeforeAll
    public static void setupAll() throws IOException {
        properties = new Properties();
        properties.load(Files.newInputStream(Paths.get("src/test/resources/test.properties")));

        String envUrl = System.getProperty("SUT_URL") != null ? System.getProperty("SUT_URL") : System.getenv("SUT_URL");
        sutUrl = (envUrl != null ? envUrl : properties.getProperty("FRONTEND_URL", "http://localhost")).replaceAll("/+$", "");
        log.info("Browser base URL: {}", sutUrl);

        String headlessProp = System.getProperty("headless") != null
                ? System.getProperty("headless")
                : properties.getProperty("HEADLESS_BROWSER", "false");

        if ("true".equalsIgnoreCase(headlessProp)) {
            log.info("Running Chrome in headless mode.");
            seleManager.setBrowser("chrome").setArguments(new String[]{"--window-size=1366,900", "--incognito", "--headless=new"});
        } else {
            seleManager.setBrowser("chrome").setArguments(new String[]{"--start-maximized", "--incognito"});
        }
        if (System.getenv("SELENOID_PRESENT") != null) {
            seleManager.setDriverUrl("http://selenium-hub:4444/wd/hub")
                    .add(new DynamicGridBrowserService().setVideo())
                    .add(new WatermarkService().setDelayOnFailure(3));
        }
    }

    @BeforeEach
    void setup(TestInfo testInfo) {
        log.info("Starting: {}", testInfo.getDisplayName());
        driver = seleManager.getDriver();
        waiter = new Waiter(driver);
    }

    /** Opens the login view of the client. */
    protected void goToLogin() {
        driver.get(sutUrl + "/#/login");
    }
}
