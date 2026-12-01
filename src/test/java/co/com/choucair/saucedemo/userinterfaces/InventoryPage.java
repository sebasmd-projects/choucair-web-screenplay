package co.com.choucair.saucedemo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class InventoryPage {

    public static final Target TITLE = Target.the("título de la página")
            .locatedBy("[data-test='title']");
    public static final Target PRODUCT_NAMES = Target.the("nombres de productos")
            .locatedBy("[data-test='inventory-item-name']");
    public static final Target PRODUCT_PRICES = Target.the("precios de productos")
            .locatedBy("[data-test='inventory-item-price']");
    public static final Target SORT_DROPDOWN = Target.the("selector de orden")
            .locatedBy("[data-test='product-sort-container']");
    public static final Target CART_LINK = Target.the("ícono del carrito")
            .locatedBy("[data-test='shopping-cart-link']");
    public static final Target CART_BADGE = Target.the("contador del carrito")
            .locatedBy("[data-test='shopping-cart-badge']");

    /** Botón de agregar/eliminar del producto cuyo nombre se indica en {0}. */
    public static final Target PRODUCT_BUTTON = Target.the("botón del producto {0}")
            .locatedBy("//div[@data-test='inventory-item-name'][normalize-space()='{0}']"
                    + "/ancestor::div[@data-test='inventory-item']//button");

    /** Precio del producto cuyo nombre se indica en {0}. */
    public static final Target PRODUCT_PRICE = Target.the("precio del producto {0}")
            .locatedBy("//div[@data-test='inventory-item-name'][normalize-space()='{0}']"
                    + "/ancestor::div[@data-test='inventory-item']//div[@data-test='inventory-item-price']");

    private InventoryPage() {
    }
}
