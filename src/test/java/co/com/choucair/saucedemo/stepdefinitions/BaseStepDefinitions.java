package co.com.choucair.saucedemo.stepdefinitions;

import co.com.choucair.saucedemo.tasks.OpenTheApplication;
import io.cucumber.java.es.Dado;
import net.serenitybdd.screenplay.Actor;

public class BaseStepDefinitions {

    @Dado("que {actor} abre la página de inicio de sesión")
    public void abreLaPaginaDeInicioDeSesion(Actor actor) {
        actor.attemptsTo(OpenTheApplication.onLoginPage());
    }
}
