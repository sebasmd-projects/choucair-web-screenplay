package co.com.choucair.saucedemo.tasks;

import co.com.choucair.saucedemo.userinterfaces.CheckoutOverviewPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class FinishPurchase {

    private FinishPurchase() {
    }

    public static Performable now() {
        return Task.where("{0} finaliza la compra", Click.on(CheckoutOverviewPage.FINISH_BUTTON));
    }
}
