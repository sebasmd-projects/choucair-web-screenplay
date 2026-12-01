package co.com.choucair.saucedemo.tasks;

import co.com.choucair.saucedemo.userinterfaces.InventoryPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class OpenCart {

    private OpenCart() {
    }

    public static Performable fromTheHeader() {
        return Task.where("{0} abre el carrito de compras", Click.on(InventoryPage.CART_LINK));
    }
}
