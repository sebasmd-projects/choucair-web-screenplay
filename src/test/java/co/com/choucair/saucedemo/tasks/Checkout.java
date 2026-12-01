package co.com.choucair.saucedemo.tasks;

import co.com.choucair.saucedemo.models.CustomerInformation;
import co.com.choucair.saucedemo.userinterfaces.CartPage;
import co.com.choucair.saucedemo.userinterfaces.CheckoutInformationPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class Checkout {

    private Checkout() {
    }

    /** Inicia el checkout desde la página del carrito. */
    public static Performable start() {
        return Task.where("{0} inicia el checkout", Click.on(CartPage.CHECKOUT_BUTTON));
    }

    /** Diligencia el formulario de información del cliente y continúa. */
    public static Performable fillInformation(CustomerInformation customer) {
        return Task.where("{0} diligencia los datos de envío",
                Enter.theValue(customer.firstName()).into(CheckoutInformationPage.FIRST_NAME),
                Enter.theValue(customer.lastName()).into(CheckoutInformationPage.LAST_NAME),
                Enter.theValue(customer.postalCode()).into(CheckoutInformationPage.POSTAL_CODE),
                Click.on(CheckoutInformationPage.CONTINUE_BUTTON));
    }
}
