// EmaApp has no data-testid: the elements are located by their ids.
class LoginPage {
  get email() { return cy.get("#email"); }
  get password() { return cy.get("#password"); }
  get submit() { return cy.get("#loginForm button[type=submit]"); }

  visit() {
    cy.visit("/#/login");
    cy.get("#loginForm").should("be.visible");
    return this;
  }

  login(email, password) {
    this.email.clear().type(email);
    this.password.clear().type(password, { log: false });
    this.submit.click();
    return this;
  }
}

module.exports = LoginPage;
