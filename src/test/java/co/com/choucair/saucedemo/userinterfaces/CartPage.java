package co.com.choucair.saucedemo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CartPage {

    public static final Target ITEM_NAMES = Target.the("productos del carrito")
            .locatedBy("[data-test='inventory-item-name']");
    public static final Target CHECKOUT_BUTTON = Target.the("botón checkout")
            .locatedBy("[data-test='checkout']");
    public static final Target CONTINUE_SHOPPING_BUTTON = Target.the("botón continuar comprando")
            .locatedBy("[data-test='continue-shopping']");

    /** Botón Remove del producto cuyo nombre se indica en {0}. */
    public static final Target REMOVE_BUTTON = Target.the("botón eliminar del producto {0}")
            .locatedBy("//div[@data-test='inventory-item-name'][normalize-space()='{0}']"
                    + "/ancestor::div[@data-test='inventory-item']//button");

    private CartPage() {
    }
}
