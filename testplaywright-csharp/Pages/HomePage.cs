using Microsoft.Playwright;

namespace EmaApp.E2ETests.Pages;

/// <summary>The client once a session is open. Ready when the menu shows the logout button.</summary>
public class HomePage : BasePage
{
    private ILocator Greeting => Page.Locator("#greeting");
    private ILocator LogoutButton => Page.Locator("#logoutButton");
    private ILocator LoginLink => Page.Locator("#navLogin");

    private HomePage(IPage page) : base(page)
    {
    }

    public static Task<HomePage> CreateAsync(IPage page) => InitAsync(new HomePage(page));

    protected override Task WaitReadyAsync() => LogoutButton.WaitForAsync();

    public async Task<string> GreetingAsync() => (await Greeting.TextContentAsync() ?? "").Trim();

    public Task<bool> IsLogoutVisibleAsync() => LogoutButton.IsVisibleAsync();

    public async Task<bool> IsLoginLinkPresentAsync() => await LoginLink.CountAsync() > 0;
}
