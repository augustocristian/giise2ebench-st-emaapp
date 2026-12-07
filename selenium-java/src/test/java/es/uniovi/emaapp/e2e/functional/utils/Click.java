package es.uniovi.emaapp.e2e.functional.utils;

import es.uniovi.emaapp.e2e.functional.common.ElementNotFoundException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Resilient click: a regular click and, if it fails, a click dispatched through JavaScript. */
public class Click {

    private static final Logger log = LoggerFactory.getLogger(Click.class);

    private Click() {
    }

    public static WebDriver element(WebDriver driver, Waiter waiter, WebElement ele) throws ElementNotFoundException {
        String tagName = ele.getTagName();
        String text = ele.getText();
        try {
            waiter.waitUntil(ExpectedConditions.elementToBeClickable(ele), "Element not clickable");
            ele.click();
            log.debug("Click.element: ele:{}:{} ==>OK", tagName, text);
            return driver;
        } catch (Exception e) {
            log.error("Click.element: ele:{}:{} ==>KO {}", tagName, text, e.getLocalizedMessage());
        }
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ele);
            log.debug("Click.element by JS: ele:{}:{} ==>OK", tagName, text);
            return driver;
        } catch (Exception e) {
            log.error("Click.element by JS: ele:{}:{} ==>KO {}", tagName, text, e.getLocalizedMessage());
        }
        throw new ElementNotFoundException("Click.element ERROR for " + tagName + ":" + text);
    }
}
