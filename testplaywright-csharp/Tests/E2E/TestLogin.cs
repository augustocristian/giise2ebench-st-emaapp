using EmaApp.E2ETests.Common;
using EmaApp.E2ETests.Pages;
using NUnit.Framework;

namespace EmaApp.E2ETests.Tests.E2E;

/// <summary>Browser test for the EmaApp login ("Como usuario quiero poder iniciar sesion en emaApp").</summary>
[TestFixture]
public class TestLogin : BaseLoggedClass
{
    [Test]
    [Description("LG-01 A user logs in and the menu reflects the session")]
    public async Task UserLoginSucceedsAndTheMenuReflectsTheSession()
    {
        var user = TestAccounts.User1;
        await GoToLoginAsync();

        var login = await LoginPage.CreateAsync(Page);
        await login.EnterEmailAsync(user.Email);
        await login.EnterPasswordAsync(user.Password);
        var home = await login.SubmitLoginAsync();

        Assert.Multiple(async () =>
        {
            var greeting = await WaitGreetingAsync(home);
            Assert.That(greeting, Does.Contain(user.Name).And.Contain($"({user.Role})"));
            Assert.That(await home.IsLogoutVisibleAsync(), Is.True);
            Assert.That(await home.IsLoginLinkPresentAsync(), Is.False);
            Assert.That(Page.Url, Does.Not.Contain("#/login"));
        });
    }

    /// <summary>The greeting is filled in right after the logout button shows: poll until it is not empty.</summary>
    private static async Task<string> WaitGreetingAsync(HomePage home)
    {
        var deadline = DateTime.UtcNow.AddSeconds(10);
        var greeting = await home.GreetingAsync();
        while (greeting.Length == 0 && DateTime.UtcNow < deadline)
        {
            await Task.Delay(100);
            greeting = await home.GreetingAsync();
        }
        return greeting;
    }
}
