"""Browser test for the EmaApp login ("Como usuario quiero poder iniciar sesion en emaApp")."""
from src.common.base_logged_class import BaseLoggedClass
from src.common.test_data import USER1


class TestLogin(BaseLoggedClass):
    async def test_user_login(self):
        """LG-01 A user logs in and the menu reflects the session"""
        home = await self.login_as(USER1)
        greeting = await home.greeting()
        assert USER1.name in greeting and f"({USER1.role})" in greeting
        assert await home.is_logout_visible()
        assert not await home.is_login_link_present()
        assert "#/login" not in await self.page.url()
