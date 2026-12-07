"""Base class for the EmaApp browser tests.

The ``page`` fixture (conftest.py) gives every test an isolated browser context,
exposed as ``self.page``. Tests interact with the UI through ``src.pages``.
"""
import logging

import pytest_asyncio

from src.browser import Page
from src.common.config import get_sut_frontend_url, get_tjob_name, load_properties
from src.common.test_data import Account
from src.pages.home_page import HomePage
from src.pages.login_page import LoginPage

log = logging.getLogger(__name__)


class BaseLoggedClass:
    properties: dict = {}
    sut_url: str = ""
    page: Page

    @classmethod
    def setup_class(cls) -> None:
        cls.properties = load_properties()
        cls.sut_url = get_sut_frontend_url(cls.properties)
        log.info("Browser base URL: %s (TJOB_NAME=%s)", cls.sut_url, get_tjob_name())

    @pytest_asyncio.fixture(autouse=True, loop_scope="session")
    async def _bind_page(self, page: Page):
        self.page = page
        yield

    async def login_as(self, account: Account) -> HomePage:
        """Signs in through the login form of the client."""
        login = await LoginPage.open(self.page, self.sut_url)
        await login.enter_email(account.email)
        await login.enter_password(account.password)
        return await login.submit_login()
