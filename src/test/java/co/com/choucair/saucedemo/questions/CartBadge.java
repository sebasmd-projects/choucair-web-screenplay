package co.com.choucair.saucedemo.questions;

import co.com.choucair.saucedemo.userinterfaces.InventoryPage;
import net.serenitybdd.screenplay.Question;

public class CartBadge {

    private CartBadge() {
    }

    /** Número que muestra el contador del carrito; 0 cuando el contador no se muestra. */
    public static Question<Integer> count() {
        return Question.about("el contador del carrito").answeredBy(actor -> {
            var badge = InventoryPage.CART_BADGE.resolveAllFor(actor);
            return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText().trim());
        });
    }
}
