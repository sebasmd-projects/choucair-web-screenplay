package co.com.choucair.saucedemo.tasks;

import co.com.choucair.saucedemo.userinterfaces.CartPage;
import co.com.choucair.saucedemo.userinterfaces.InventoryPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class RemoveProductFromCart {

    private RemoveProductFromCart() {
    }

    /** Elimina el producto desde el catálogo (el botón Add to cart cambia a Remove). */
    public static Performable fromTheCatalog(String productName) {
        return Task.where("{0} elimina '" + productName + "' desde el catálogo",
                Click.on(InventoryPage.PRODUCT_BUTTON.of(productName)));
    }

    /** Elimina el producto desde la página del carrito. */
    public static Performable fromTheCartPage(String productName) {
        return Task.where("{0} elimina '" + productName + "' desde el carrito",
                Click.on(CartPage.REMOVE_BUTTON.of(productName)));
    }
}
