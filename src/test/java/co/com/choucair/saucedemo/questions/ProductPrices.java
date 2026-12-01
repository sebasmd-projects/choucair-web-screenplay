package co.com.choucair.saucedemo.questions;

import co.com.choucair.saucedemo.userinterfaces.InventoryPage;
import co.com.choucair.saucedemo.utils.Prices;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.math.BigDecimal;
import java.util.List;

public class ProductPrices {

    private ProductPrices() {
    }

    /** Precios de todos los productos listados, en el orden en que se muestran. */
    public static Question<List<BigDecimal>> listed() {
        return Question.about("los precios de los productos listados").answeredBy(
                actor -> Text.ofEach(InventoryPage.PRODUCT_PRICES).answeredBy(actor).stream()
                        .map(Prices::parse)
                        .toList());
    }

    /** Precios de los productos indicados por nombre. */
    public static Question<List<BigDecimal>> of(List<String> productNames) {
        return Question.about("los precios de " + String.join(", ", productNames)).answeredBy(
                actor -> productNames.stream()
                        .map(name -> Prices.parse(Text.of(InventoryPage.PRODUCT_PRICE.of(name)).answeredBy(actor)))
                        .toList());
    }
}
