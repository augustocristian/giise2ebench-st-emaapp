package es.uniovi.emaapp.e2e.functional.tests.e2e;

import es.uniovi.emaapp.e2e.functional.common.Accounts;
import es.uniovi.emaapp.e2e.functional.common.BaseLoggedClass;
import es.uniovi.emaapp.e2e.functional.pages.HomePage;
import es.uniovi.emaapp.e2e.functional.pages.LoginPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Browser test for the login ("Como usuario quiero poder iniciar sesion en emaApp"). */
class TestLogin extends BaseLoggedClass {

    @Test
    @DisplayName("LG-01 A user logs in and the menu reflects the session")
    void testUserLogin() throws Exception {
        Accounts.Account user = Accounts.USER1;
        goToLogin();

        HomePage home = new LoginPage(driver, waiter)
                .enterEmail(user.email())
                .enterPassword(user.password())
                .submitLogin();

        String greeting = home.getGreeting();
        Assertions.assertTrue(greeting.contains(user.name()) && greeting.contains("(" + user.role() + ")"),
                "The greeting must show the name and the role, got: " + greeting);
        Assertions.assertTrue(home.isLogoutVisible(), "The logout button must be in the menu");
        Assertions.assertFalse(home.isLoginLinkPresent(), "The login link must not be in the menu");
        Assertions.assertFalse(home.getCurrentUrl().contains("#/login"), "The session must leave the login view");
    }
}
