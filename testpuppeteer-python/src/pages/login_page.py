"""Page object for the login form (#/login): ready once the form is visible."""
from typing import Self

from src.browser import Page
from src.pages.base_page import BasePage
from src.pages.home_page import HomePage


class LoginPage(BasePage):
    FORM = "#loginForm"
    EMAIL = "#email"
    PASSWORD = "#password"
    SUBMIT = "#loginForm button[type=submit]"
    ERROR = "#alert .alert"

    @classmethod
    async def open(cls, page: Page, base_url: str) -> Self:
        await page.goto(f"{base_url}/#/login")
        return await cls.create(page)

    async def _wait_ready(self) -> None:
        await self.locator(self.FORM).wait_for("visible")

    async def enter_email(self, email: str) -> Self:
        await self.fill(self.EMAIL, email)
        return self

    async def enter_password(self, password: str) -> Self:
        await self.fill(self.PASSWORD, password)
        return self

    async def submit_login(self) -> HomePage:
        """Submits valid credentials and waits until the session is established (greeting in the menu)."""
        await self.click(self.SUBMIT)
        return await HomePage.create(self.page)
