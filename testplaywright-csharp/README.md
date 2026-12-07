# EmaApp test suite (Playwright + C#)

End-to-end suite for **EmaApp** with C# (.NET 8), NUnit and Microsoft.Playwright. It currently holds the login test
([`Tests/E2E/TestLogin.cs`](Tests/E2E/TestLogin.cs)), the same scenario as in the other three suites.

## Requirements

- .NET SDK 8 and PowerShell 7 (`pwsh`) to install the browser.
- A running SUT (client on `http://localhost`): `deploy.sh` / `deploy.ps1` from the repository root.

## Run

```bash
cd testplaywright-csharp
dotnet build
pwsh bin/Debug/net8.0/playwright.ps1 install --with-deps chromium    # once: downloads the browser
dotnet test
HEADED=1 dotnet test                                                  # watch the browser
dotnet format --verify-no-changes                                     # style check, also run by CI
```

Results: `dotnet test --logger "trx;LogFileName=results.trx" --results-directory TestResults`.

## Configuration

`resources/test.properties` holds the defaults (`FRONTEND_URL`); the `SUT_URL` environment variable overrides the URL.

## Layout

| Path | Contents |
|---|---|
| `Common/` | `EmaAppConfig` (configuration), `BaseLoggedClass` (base test class), `TestAccounts` (seed accounts) |
| `Pages/` | Page objects (`BasePage`, `LoginPage`, `HomePage`), built with the async `CreateAsync` factory |
| `Tests/E2E/TestLogin.cs` | The E2E test |

EmaApp has no `data-testid`: the page objects locate the elements by their ids.
