package co.com.choucair.saucedemo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutOverviewPage {

    public static final Target ITEM_NAMES = Target.the("productos del resumen")
            .locatedBy("[data-test='inventory-item-name']");
    public static final Target ITEM_PRICES = Target.the("precios del resumen")
            .locatedBy("[data-test='inventory-item-price']");
    public static final Target SUBTOTAL_LABEL = Target.the("subtotal del pedido")
            .locatedBy("[data-test='subtotal-label']");
    public static final Target TAX_LABEL = Target.the("impuestos del pedido")
            .locatedBy("[data-test='tax-label']");
    public static final Target TOTAL_LABEL = Target.the("total del pedido")
            .locatedBy("[data-test='total-label']");
    public static final Target FINISH_BUTTON = Target.the("botón finalizar")
            .locatedBy("[data-test='finish']");

    private CheckoutOverviewPage() {
    }
}
