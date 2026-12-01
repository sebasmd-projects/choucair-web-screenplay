package co.com.choucair.saucedemo.tasks;

import co.com.choucair.saucedemo.userinterfaces.InventoryPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import java.util.List;

public class AddProductsToCart {

    private AddProductsToCart() {
    }

    public static Performable named(List<String> productNames) {
        Performable[] clicks = productNames.stream()
                .map(name -> Click.on(InventoryPage.PRODUCT_BUTTON.of(name)))
                .toArray(Performable[]::new);
        return Task.where("{0} agrega al carrito: " + String.join(", ", productNames), clicks);
    }
}
