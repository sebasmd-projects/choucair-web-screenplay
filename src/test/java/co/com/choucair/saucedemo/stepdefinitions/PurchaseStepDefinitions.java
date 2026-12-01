package co.com.choucair.saucedemo.stepdefinitions;

import co.com.choucair.saucedemo.models.CustomerInformation;
import co.com.choucair.saucedemo.questions.ConfirmationMessage;
import co.com.choucair.saucedemo.questions.ErrorMessage;
import co.com.choucair.saucedemo.questions.OrderSubtotal;
import co.com.choucair.saucedemo.questions.ProductPrices;
import co.com.choucair.saucedemo.questions.ProductsInCart;
import co.com.choucair.saucedemo.tasks.AddProductsToCart;
import co.com.choucair.saucedemo.tasks.Checkout;
import co.com.choucair.saucedemo.tasks.FinishPurchase;
import co.com.choucair.saucedemo.tasks.OpenCart;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;

import java.math.BigDecimal;
import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class PurchaseStepDefinitions {

    static final String SELECTED_PRODUCTS = "productos seleccionados";
    static final String EXPECTED_SUBTOTAL = "subtotal esperado";

    @Cuando("{actor} agrega al carrito los siguientes productos:")
    public void agregaAlCarritoLosProductos(Actor actor, DataTable tabla) {
        List<String> productos = tabla.asList();
        BigDecimal subtotalEsperado = actor.asksFor(ProductPrices.of(productos)).stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        actor.remember(SELECTED_PRODUCTS, productos);
        actor.remember(EXPECTED_SUBTOTAL, subtotalEsperado);
        actor.attemptsTo(AddProductsToCart.named(productos));
    }

    @Y("{actor} abre el carrito")
    public void abreElCarrito(Actor actor) {
        actor.attemptsTo(OpenCart.fromTheHeader());
    }

    @Entonces("{actor} ve en el carrito únicamente los productos seleccionados")
    public void veEnElCarritoLosProductosSeleccionados(Actor actor) {
        List<String> productos = actor.recall(SELECTED_PRODUCTS);
        actor.should(seeThat(ProductsInCart.names(), containsInAnyOrder(productos.toArray(String[]::new))));
    }

    @Cuando("{actor} inicia el checkout")
    public void iniciaElCheckout(Actor actor) {
        actor.attemptsTo(Checkout.start());
    }

    @Y("{actor} registra sus datos de envío:")
    public void registraSusDatosDeEnvio(Actor actor, CustomerInformation cliente) {
        actor.attemptsTo(Checkout.fillInformation(cliente));
    }

    @Entonces("{actor} ve en el resumen el subtotal igual a la suma de los precios de los productos")
    public void veElSubtotalIgualALaSuma(Actor actor) {
        BigDecimal esperado = actor.recall(EXPECTED_SUBTOTAL);
        BigDecimal mostrado = actor.asksFor(OrderSubtotal.displayed());
        assertThat(mostrado)
                .as("subtotal mostrado en el resumen vs. suma de los precios")
                .isEqualByComparingTo(esperado);
    }

    @Cuando("{actor} finaliza la compra")
    public void finalizaLaCompra(Actor actor) {
        actor.attemptsTo(FinishPurchase.now());
    }

    @Entonces("{actor} ve el mensaje de confirmación {string}")
    public void veElMensajeDeConfirmacion(Actor actor, String mensaje) {
        actor.should(seeThat(ConfirmationMessage.displayed(), equalTo(mensaje)));
    }

    @Entonces("{actor} ve el error de checkout {string}")
    public void veElErrorDeCheckout(Actor actor, String mensaje) {
        actor.should(seeThat(ErrorMessage.displayed(), containsString(mensaje)));
    }
}
