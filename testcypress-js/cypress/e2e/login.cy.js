const LoginPage = require("../support/pages/LoginPage");
const HomePage = require("../support/pages/HomePage");
const users = require("../fixtures/users.json");

describe("EmaApp login", () => {
  const login = new LoginPage();
  const home = new HomePage();

  it("LG-01 logs in as a user and the menu reflects the session", () => {
    const { email, password, name, role } = users.user1;
    login.visit().login(email, password);

    home.logoutButton.should("be.visible");
    home.greeting.should("contain", name).and("contain", `(${role})`);
    home.loginLink.should("not.exist");
    cy.location("hash").should("not.include", "/login");
  });
});
