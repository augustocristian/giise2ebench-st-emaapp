using Microsoft.Playwright.NUnit;
using NUnit.Framework;

namespace EmaApp.E2ETests.Common;

/// <summary>
/// Base class for the EmaApp browser tests. Port of the testselenium-java BaseLoggedClass.
///
/// <see cref="PageTest"/> launches one Chromium per worker and gives every test a fresh page in its
/// own browser context, so there is no session clearing between tests.
/// </summary>
public abstract class BaseLoggedClass : PageTest
{
    protected string SutUrl { get; private set; } = string.Empty;

    [OneTimeSetUp]
    public void LoggedFixtureSetup()
    {
        SutUrl = EmaAppConfig.GetFrontendBaseUrl();
        TestContext.Progress.WriteLine($"Browser base URL: {SutUrl}");
    }

    [SetUp]
    public void LoggedTestSetup()
    {
        // Same 20 s default as the Selenium suite.
        Page.SetDefaultTimeout(20_000);
    }

    /// <summary>Navigates to the login view of the client (each test already starts with clean storage).</summary>
    protected async Task GoToLoginAsync() => await Page.GotoAsync($"{SutUrl}/#/login");
}
