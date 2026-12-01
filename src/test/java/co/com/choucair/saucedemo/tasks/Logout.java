package co.com.choucair.saucedemo.tasks;

import co.com.choucair.saucedemo.userinterfaces.HeaderMenu;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class Logout {

    private Logout() {
    }

    public static Performable ofTheStore() {
        return Task.where("{0} cierra la sesión desde el menú",
                Click.on(HeaderMenu.MENU_BUTTON),
                Click.on(HeaderMenu.LOGOUT_LINK));
    }
}
