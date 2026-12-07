using Microsoft.Playwright;

namespace EmaApp.E2ETests.Pages;

/// <summary>Page object for the login view (#/login). Ready once the login form is visible.</summary>
public class LoginPage : BasePage
{
    private ILocator Email => Page.Locator("#email");
    private ILocator Password => Page.Locator("#password");
    private ILocator Submit => Page.Locator("#loginForm button[type=submit]");

    private LoginPage(IPage page) : base(page)
    {
    }

    public static Task<LoginPage> CreateAsync(IPage page) => InitAsync(new LoginPage(page));

    protected override Task WaitReadyAsync() => Page.Locator("#loginForm").WaitForAsync();

    public async Task<LoginPage> EnterEmailAsync(string email)
    {
        await Email.FillAsync(email);
        return this;
    }

    public async Task<LoginPage> EnterPasswordAsync(string password)
    {
        await Password.FillAsync(password);
        return this;
    }

    /// <summary>Submits the form and waits until the session is established.</summary>
    public async Task<HomePage> SubmitLoginAsync()
    {
        await Submit.ClickAsync();
        return await HomePage.CreateAsync(Page);
    }
}
