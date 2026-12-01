package co.com.choucair.saucedemo.models;

/**
 * Credenciales de acceso a la tienda.
 */
public record Credentials(String username, String password) {

    @Override
    public String toString() {
        return "usuario '" + username + "'";
    }
}
