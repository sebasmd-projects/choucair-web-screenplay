package co.com.choucair.saucedemo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutInformationPage {

    public static final Target FIRST_NAME = Target.the("campo nombre")
            .locatedBy("[data-test='firstName']");
    public static final Target LAST_NAME = Target.the("campo apellido")
            .locatedBy("[data-test='lastName']");
    public static final Target POSTAL_CODE = Target.the("campo código postal")
            .locatedBy("[data-test='postalCode']");
    public static final Target CONTINUE_BUTTON = Target.the("botón continuar")
            .locatedBy("[data-test='continue']");
    public static final Target ERROR_MESSAGE = Target.the("mensaje de error del checkout")
            .locatedBy("[data-test='error']");

    private CheckoutInformationPage() {
    }
}
