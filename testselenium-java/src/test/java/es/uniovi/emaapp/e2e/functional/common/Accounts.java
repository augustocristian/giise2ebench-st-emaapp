package es.uniovi.emaapp.e2e.functional.common;

/** Seed accounts of EmaApp ("Datos iniciales" created by emaapp-backend and emaapp-auth). */
public final class Accounts {

    private Accounts() {
    }

    /** A seeded account: credentials, the name shown in the menu greeting and its role. */
    public record Account(String email, String password, String name, String role) {
    }

    public static final Account USER1 = new Account("user1@mail.es", "user1", "Uxue Alonso", "USUARIO");
}
