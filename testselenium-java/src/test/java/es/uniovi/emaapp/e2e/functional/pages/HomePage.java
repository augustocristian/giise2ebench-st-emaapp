package es.uniovi.emaapp.e2e.functional.pages;

import es.uniovi.emaapp.e2e.functional.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** The client once a session is open. Ready when the menu shows the logout button and the greeting. */
public class HomePage extends BasePage {

    private static final By GREETING = By.id("greeting");
    private static final By LOGOUT = By.id("logoutButton");
    private static final By LOGIN_LINK = By.id("navLogin");

    public HomePage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
        waiter.waitForSession();
    }

    public String getGreeting() {
        return textOf(GREETING).trim();
    }

    public boolean isLogoutVisible() {
        return isPresent(LOGOUT);
    }

    public boolean isLoginLinkPresent() {
        return isPresent(LOGIN_LINK);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
