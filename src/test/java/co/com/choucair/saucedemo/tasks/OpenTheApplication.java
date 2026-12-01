package co.com.choucair.saucedemo.tasks;

import co.com.choucair.saucedemo.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class OpenTheApplication {

    private OpenTheApplication() {
    }

    public static Performable onLoginPage() {
        return Task.where("{0} abre la página de inicio de sesión de SauceDemo",
                Open.browserOn().the(LoginPage.class));
    }
}
