const LoginPage = require("./pages/LoginPage");

/** Logs in through the UI form of the client. */
Cypress.Commands.add("loginAs", (email, password) => {
  new LoginPage().visit().login(email, password);
});
