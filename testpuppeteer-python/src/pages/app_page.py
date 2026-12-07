"""Base of the pages of the authenticated area that live at a fixed path."""
from typing import Self

from src.browser import Page
from src.pages.base_page import BasePage


class AppPage(BasePage):
    PATH = "/"
    TOAST_OK = ".alert.ok.toast"
    TOAST_ERROR = ".alert.error.toast"

    @classmethod
    async def open(cls, page: Page, base_url: str, path: str | None = None) -> Self:
        """Navigates to the page (``PATH`` unless a concrete path is given) and waits until it is ready."""
        await page.goto(base_url + (path if path is not None else cls.PATH))
        return await cls.create(page)

    async def current_url(self) -> str:
        return await self.page.url()

    async def wait_for_ok_toast(self) -> str:
        """Waits for the success notification and returns its text."""
        toast = self.locator(self.TOAST_OK).first()
        await toast.wait_for("visible")
        return (await toast.text()).strip()

    async def wait_for_error_toast(self) -> str:
        toast = self.locator(self.TOAST_ERROR).first()
        await toast.wait_for("visible")
        return (await toast.text()).strip()

    async def disable_client_validation(self, form_selector: str) -> None:
        """Turns off the browser-side form validation so the server-side rules can be exercised."""
        await self.page.evaluate(
            "(selector) => { document.querySelector(selector).noValidate = true; }", form_selector)
