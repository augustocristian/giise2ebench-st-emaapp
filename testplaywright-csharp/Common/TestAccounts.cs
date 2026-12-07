namespace EmaApp.E2ETests.Common;

/// <summary>Seed accounts of EmaApp ("Datos iniciales" created by emaapp-backend and emaapp-auth).</summary>
public static class TestAccounts
{
    public sealed record Account(string Email, string Password, string Name, string Role);

    public static readonly Account User1 = new("user1@mail.es", "user1", "Uxue Alonso", "USUARIO");
}
