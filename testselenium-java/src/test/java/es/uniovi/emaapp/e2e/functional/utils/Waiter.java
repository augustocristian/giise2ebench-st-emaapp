package es.uniovi.emaapp.e2e.functional.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/** Explicit waits; each {@code waitFor*} is the readiness condition of one page object. */
public class Waiter {

    private static final Logger log = LoggerFactory.getLogger(Waiter.class);
    private static final int WAIT_SECONDS = 20;

    private final WebDriverWait wait;

    public Waiter(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_SECONDS));
    }

    /** Waits for the condition; on timeout throws a TimeoutException carrying {@code errorMessage}. */
    public void waitUntil(ExpectedCondition<?> condition, String errorMessage) {
        try {
            wait.until(condition);
        } catch (TimeoutException e) {
            log.error(errorMessage);
            throw new TimeoutException("\"" + errorMessage + "\" > " + e.getMessage());
        }
    }

    public void waitForLoginPage() {
        waitUntil(ExpectedConditions.visibilityOfElementLocated(By.id("loginForm")), "Login page did not load");
    }

    /** The session is established when the logout button shows and the greeting of the menu is filled in. */
    public void waitForSession() {
        waitUntil(ExpectedConditions.visibilityOfElementLocated(By.id("logoutButton")),
                "The logout button did not appear after login");
        waitUntil(d -> !d.findElement(By.id("greeting")).getText().isBlank(),
                "The greeting of the menu was not filled in after login");
    }
}
