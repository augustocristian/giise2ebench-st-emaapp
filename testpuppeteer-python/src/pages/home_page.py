"""Page object for the client once a session is open: ready when the menu greeting is filled in."""
from src.pages.base_page import BasePage


class HomePage(BasePage):
    GREETING = "#greeting"
    LOGOUT = "#logoutButton"
    NAV_LOGIN = "#navLogin"

    async def _wait_ready(self) -> None:
        await self.locator(self.LOGOUT).wait_for("visible")

        async def greeted() -> bool:
            return bool((await self.greeting()).strip())

        await self.wait_until(greeted, "the greeting of the menu to be filled in")

    async def greeting(self) -> str:
        return await self.locator(self.GREETING).text()

    async def is_logout_visible(self) -> bool:
        return await self.is_visible(self.LOGOUT)

    async def is_login_link_present(self) -> bool:
        return await self.locator(self.NAV_LOGIN).count() > 0
