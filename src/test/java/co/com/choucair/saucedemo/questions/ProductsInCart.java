package co.com.choucair.saucedemo.questions;

import co.com.choucair.saucedemo.userinterfaces.CartPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.List;

public class ProductsInCart {

    private ProductsInCart() {
    }

    public static Question<List<String>> names() {
        return Question.about("los productos del carrito").answeredBy(
                actor -> Text.ofEach(CartPage.ITEM_NAMES).answeredBy(actor).stream()
                        .map(String::trim)
                        .toList());
    }
}
