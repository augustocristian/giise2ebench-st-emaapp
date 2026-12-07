using Microsoft.Playwright;

namespace EmaApp.E2ETests.Pages;

/// <summary>
/// Base class for the page objects. Locator actions already auto-wait, so pages call them directly.
/// </summary>
public abstract class BasePage
{
    protected readonly IPage Page;

    protected BasePage(IPage page)
    {
        Page = page;
    }

    /// <summary>Page-specific readiness wait. Constructors cannot be async, so each page exposes a
    /// <c>CreateAsync</c> factory that calls <see cref="InitAsync{T}"/>.</summary>
    protected virtual Task WaitReadyAsync() => Task.CompletedTask;

    protected static async Task<T> InitAsync<T>(T instance) where T : BasePage
    {
        await instance.WaitReadyAsync();
        return instance;
    }
}
