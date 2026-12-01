package co.com.choucair.saucedemo.questions;

import co.com.choucair.saucedemo.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ErrorMessage {

    private ErrorMessage() {
    }

    public static Question<String> displayed() {
        return Question.about("el mensaje de error").answeredBy(
                actor -> Text.of(LoginPage.ERROR_MESSAGE).answeredBy(actor).trim());
    }
}
