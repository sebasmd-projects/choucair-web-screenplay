package co.com.choucair.saucedemo.stepdefinitions;

import co.com.choucair.saucedemo.questions.ErrorMessage;
import co.com.choucair.saucedemo.questions.PageTitle;
import co.com.choucair.saucedemo.tasks.Login;
import co.com.choucair.saucedemo.tasks.Logout;
import co.com.choucair.saucedemo.tasks.OpenTheApplication;
import co.com.choucair.saucedemo.userinterfaces.LoginPage;
import co.com.choucair.saucedemo.utils.Constants;
import co.com.choucair.saucedemo.utils.TestData;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.Actor;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinitions {

    @Dado("que {actor} abre la página de inicio de sesión")
    public void abreLaPaginaDeInicioDeSesion(Actor actor) {
        actor.attemptsTo(OpenTheApplication.onLoginPage());
    }

    @Dado("que {actor} inició sesión con el usuario {string}")
    public void inicioSesionConElUsuario(Actor actor, String usuario) {
        actor.attemptsTo(
                OpenTheApplication.onLoginPage(),
                Login.with(TestData.validPasswordFor(usuario)));
    }

    @Cuando("{actor} inicia sesión con el usuario {string} y la contraseña correcta")
    public void iniciaSesionConContrasenaCorrecta(Actor actor, String usuario) {
        actor.attemptsTo(Login.with(TestData.validPasswordFor(usuario)));
    }

    @Cuando("{actor} inicia sesión con el usuario {string} y la contraseña {string}")
    public void iniciaSesionConCredenciales(Actor actor, String usuario, String contrasena) {
        actor.attemptsTo(Login.with(usuario, contrasena));
    }

    @Cuando("{actor} cierra la sesión")
    public void cierraLaSesion(Actor actor) {
        actor.attemptsTo(Logout.ofTheStore());
    }

    @Entonces("{actor} ve la página de productos")
    public void veLaPaginaDeProductos(Actor actor) {
        actor.should(seeThat(PageTitle.displayed(), equalTo(Constants.PRODUCTS_TITLE)));
    }

    @Entonces("{actor} ve el mensaje de error {string}")
    public void veElMensajeDeError(Actor actor, String mensaje) {
        actor.should(seeThat(ErrorMessage.displayed(), containsString(mensaje)));
    }

    @Entonces("{actor} regresa a la página de inicio de sesión")
    public void regresaALaPaginaDeInicioDeSesion(Actor actor) {
        actor.attemptsTo(
                Ensure.that(LoginPage.LOGIN_BUTTON).isDisplayed(),
                Ensure.that(LoginPage.USERNAME).isDisplayed());
    }
}
