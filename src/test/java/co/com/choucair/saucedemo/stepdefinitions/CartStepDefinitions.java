package co.com.choucair.saucedemo.stepdefinitions;

import co.com.choucair.saucedemo.models.SortOrder;
import co.com.choucair.saucedemo.questions.CartBadge;
import co.com.choucair.saucedemo.questions.ProductPrices;
import co.com.choucair.saucedemo.questions.ProductsInCart;
import co.com.choucair.saucedemo.tasks.AddProductsToCart;
import co.com.choucair.saucedemo.tasks.OpenCart;
import co.com.choucair.saucedemo.tasks.RemoveProductFromCart;
import co.com.choucair.saucedemo.tasks.SortProducts;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.equalTo;

public class CartStepDefinitions {

    @Cuando("{actor} agrega al carrito el producto {string}")
    public void agregaAlCarritoElProducto(Actor actor, String producto) {
        actor.attemptsTo(AddProductsToCart.named(List.of(producto)));
    }

    @Y("{actor} elimina del catálogo el producto {string}")
    public void eliminaDelCatalogoElProducto(Actor actor, String producto) {
        actor.attemptsTo(RemoveProductFromCart.fromTheCatalog(producto));
    }

    @Y("{actor} elimina del carrito el producto {string}")
    public void eliminaDelCarritoElProducto(Actor actor, String producto) {
        actor.attemptsTo(RemoveProductFromCart.fromTheCartPage(producto));
    }

    @Y("{actor} abre el carrito de compras")
    public void abreElCarritoDeCompras(Actor actor) {
        actor.attemptsTo(OpenCart.fromTheHeader());
    }

    @Entonces("{actor} ve el contador del carrito con {int} producto(s)")
    public void veElContadorDelCarrito(Actor actor, int cantidad) {
        actor.should(seeThat(CartBadge.count(), equalTo(cantidad)));
    }

    @Entonces("{actor} no ve contador en el carrito")
    public void noVeContadorEnElCarrito(Actor actor) {
        actor.should(seeThat(CartBadge.count(), equalTo(0)));
    }

    @Entonces("{actor} ve en el carrito solamente el producto {string}")
    public void veEnElCarritoSolamenteElProducto(Actor actor, String producto) {
        actor.should(seeThat(ProductsInCart.names(), contains(producto)));
    }

    @Cuando("{actor} ordena los productos por {string}")
    public void ordenaLosProductosPor(Actor actor, String criterio) {
        actor.attemptsTo(SortProducts.by(SortOrder.fromLabel(criterio)));
    }

    @Entonces("{actor} ve los productos ordenados por precio de forma {word}")
    public void veLosProductosOrdenadosPorPrecio(Actor actor, String sentido) {
        List<BigDecimal> precios = actor.asksFor(ProductPrices.listed());
        Comparator<BigDecimal> orden = "ascendente".equals(sentido)
                ? Comparator.naturalOrder()
                : Comparator.reverseOrder();
        assertThat(precios)
                .as("precios mostrados en orden " + sentido)
                .hasSizeGreaterThan(1)
                .isSortedAccordingTo(orden);
    }
}
