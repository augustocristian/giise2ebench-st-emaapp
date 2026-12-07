// The client once a session is open: the menu shows the greeting and the logout button.
class HomePage {
  get greeting() { return cy.get("#greeting"); }
  get logoutButton() { return cy.get("#logoutButton"); }
  get loginLink() { return cy.get("#navLogin"); }
}

module.exports = HomePage;
