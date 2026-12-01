package co.com.choucair.saucedemo.utils;

import co.com.choucair.saucedemo.models.Credentials;

/**
 * Datos de prueba públicos de SauceDemo (https://www.saucedemo.com).
 */
public final class TestData {

    private TestData() {
    }

    /** Credenciales válidas (contraseña pública del sitio) para el usuario indicado. */
    public static Credentials validPasswordFor(String username) {
        return new Credentials(username, Constants.VALID_PASSWORD);
    }

    public static Credentials standardUser() {
        return validPasswordFor(Constants.STANDARD_USER);
    }
}
