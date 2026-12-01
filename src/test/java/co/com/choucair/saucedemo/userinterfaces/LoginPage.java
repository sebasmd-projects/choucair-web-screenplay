package co.com.choucair.saucedemo.userinterfaces;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("https://www.saucedemo.com")
public class LoginPage extends PageObject {

    public static final Target USERNAME = Target.the("campo usuario").located(org.openqa.selenium.By.id("user-name"));
    public static final Target PASSWORD = Target.the("campo contraseña").located(org.openqa.selenium.By.id("password"));
    public static final Target LOGIN_BUTTON = Target.the("botón login").located(org.openqa.selenium.By.id("login-button"));
    public static final Target ERROR_MESSAGE = Target.the("mensaje de error")
            .locatedBy("[data-test='error']");

    private LoginPage() {
    }
}
