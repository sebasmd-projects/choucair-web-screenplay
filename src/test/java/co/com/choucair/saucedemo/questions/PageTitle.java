package co.com.choucair.saucedemo.questions;

import co.com.choucair.saucedemo.userinterfaces.InventoryPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class PageTitle {

    private PageTitle() {
    }

    public static Question<String> displayed() {
        return Question.about("el título de la página").answeredBy(
                actor -> Text.of(InventoryPage.TITLE).answeredBy(actor).trim());
    }
}
