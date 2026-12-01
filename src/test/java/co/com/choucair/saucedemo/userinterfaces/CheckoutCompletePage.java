package co.com.choucair.saucedemo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutCompletePage {

    public static final Target CONFIRMATION_HEADER = Target.the("mensaje de confirmación")
            .locatedBy("[data-test='complete-header']");
    public static final Target BACK_HOME_BUTTON = Target.the("botón volver a productos")
            .locatedBy("[data-test='back-to-products']");

    private CheckoutCompletePage() {
    }
}
