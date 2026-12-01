package co.com.choucair.saucedemo.questions;

import co.com.choucair.saucedemo.userinterfaces.CheckoutCompletePage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ConfirmationMessage {

    private ConfirmationMessage() {
    }

    public static Question<String> displayed() {
        return Question.about("el mensaje de confirmación").answeredBy(
                actor -> Text.of(CheckoutCompletePage.CONFIRMATION_HEADER).answeredBy(actor).trim());
    }
}
