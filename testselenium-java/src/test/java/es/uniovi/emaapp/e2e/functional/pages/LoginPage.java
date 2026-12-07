package es.uniovi.emaapp.e2e.functional.pages;

import es.uniovi.emaapp.e2e.functional.common.ElementNotFoundException;
import es.uniovi.emaapp.e2e.functional.utils.Waiter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page object for the login view (#/login). Ready once the login form is visible. */
public class LoginPage extends BasePage {

    private static final By EMAIL = By.id("email");
    private static final By PASSWORD = By.id("password");
    private static final By SUBMIT = By.cssSelector("#loginForm button[type=submit]");

    public LoginPage(WebDriver driver, Waiter waiter) {
        super(driver, waiter);
        waiter.waitForLoginPage();
    }

    public LoginPage enterEmail(String email) {
        fill(EMAIL, email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        fill(PASSWORD, password);
        return this;
    }

    /** Submits the form and waits until the session is established. */
    public HomePage submitLogin() throws ElementNotFoundException {
        click(SUBMIT);
        return new HomePage(driver, waiter);
    }
}
