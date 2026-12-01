package co.com.choucair.saucedemo.models;

import java.util.Arrays;

/**
 * Criterios de ordenamiento del catálogo: etiqueta usada en los features y texto visible de la opción en el sitio.
 */
public enum SortOrder {
    NAME_A_TO_Z("nombre de A a Z", "Name (A to Z)"),
    NAME_Z_TO_A("nombre de Z a A", "Name (Z to A)"),
    PRICE_LOW_TO_HIGH("precio de menor a mayor", "Price (low to high)"),
    PRICE_HIGH_TO_LOW("precio de mayor a menor", "Price (high to low)");

    private final String label;
    private final String visibleText;

    SortOrder(String label, String visibleText) {
        this.label = label;
        this.visibleText = visibleText;
    }

    public String visibleText() {
        return visibleText;
    }

    public static SortOrder fromLabel(String label) {
        return Arrays.stream(values())
                .filter(order -> order.label.equalsIgnoreCase(label))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Criterio de orden desconocido: " + label));
    }
}
