package co.com.choucair.saucedemo.models;

/**
 * Datos del cliente solicitados en el paso de checkout.
 */
public record CustomerInformation(String firstName, String lastName, String postalCode) {
}
