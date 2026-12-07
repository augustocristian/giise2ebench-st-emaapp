namespace EmaApp.E2ETests.Common;

/// <summary>
/// Loads the test configuration from resources/test.properties (flat KEY=VALUE lines, same keys as
/// the testselenium-java suite). The SUT_URL environment variable overrides the base URL.
/// </summary>
public static class EmaAppConfig
{
    private static readonly Lazy<IReadOnlyDictionary<string, string>> PropertiesLazy = new(LoadProperties);

    public static IReadOnlyDictionary<string, string> Properties => PropertiesLazy.Value;

    private static Dictionary<string, string> LoadProperties()
    {
        var path = Path.Combine(AppContext.BaseDirectory, "resources", "test.properties");
        var result = new Dictionary<string, string>();
        foreach (var rawLine in File.ReadAllLines(path))
        {
            var line = rawLine.Trim();
            if (line.Length == 0 || line.StartsWith('#') || !line.Contains('='))
                continue;
            var separatorIndex = line.IndexOf('=');
            result[line[..separatorIndex].Trim()] = line[(separatorIndex + 1)..].Trim();
        }
        return result;
    }

    /// <summary>Base URL of the client, without trailing slash: SUT_URL env var, else the FRONTEND_URL property.</summary>
    public static string GetFrontendBaseUrl() =>
        (Environment.GetEnvironmentVariable("SUT_URL") is { Length: > 0 } url
            ? url
            : Properties.GetValueOrDefault("FRONTEND_URL", "http://localhost")).TrimEnd('/');
}
