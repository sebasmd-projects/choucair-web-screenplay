package co.com.choucair.saucedemo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class HeaderMenu {

    public static final Target MENU_BUTTON = Target.the("botón del menú")
            .locatedBy("#react-burger-menu-btn");
    public static final Target LOGOUT_LINK = Target.the("opción cerrar sesión")
            .locatedBy("#logout_sidebar_link");

    private HeaderMenu() {
    }
}
