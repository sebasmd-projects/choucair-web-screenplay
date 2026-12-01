package co.com.choucair.saucedemo.questions;

import co.com.choucair.saucedemo.userinterfaces.CheckoutOverviewPage;
import co.com.choucair.saucedemo.utils.Prices;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.math.BigDecimal;

public class OrderSubtotal {

    private OrderSubtotal() {
    }

    public static Question<BigDecimal> displayed() {
        return Question.about("el subtotal del pedido").answeredBy(
                actor -> Prices.parse(Text.of(CheckoutOverviewPage.SUBTOTAL_LABEL).answeredBy(actor)));
    }
}
