package com.saucedemo.stepdefinitions;

import com.saucedemo.tasks.AddProducts;
import com.saucedemo.tasks.CompletePurchase;
import com.saucedemo.tasks.Login;
import com.saucedemo.ui.CheckoutPage;
import com.saucedemo.ui.ProductsPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import net.serenitybdd.annotations.Managed;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

import static com.saucedemo.ui.CheckoutPage.ITEMS_DEL_CARRITO;
import static com.saucedemo.utils.Constants.*;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;
import static org.hamcrest.Matchers.equalTo;

public class ShoppingStepDefinitions {

    //@Managed(driver = "chrome")
    private WebDriver browser;
    private static EnvironmentVariables environmentVariables;

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("el actor abre la página de SauceDemo")
    public void elActorAbreLaPaginaDeSauceDemo() {
        theActorCalled(ACTOR).can(BrowseTheWeb.with(browser));
    }

    @When("se autentica como cliente")
    public void seAutenticaComoCliente() {
        String user = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(USER_NAME);
        String pwd = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(PWD);
        theActorInTheSpotlight().attemptsTo(
                Login.withCredentials(user, pwd)
        );

        theActorInTheSpotlight().should(
                seeThat(
                        WebElementQuestion.the(CheckoutPage.TITULO_PAGINA),
                        WebElementStateMatchers.containsText("Products"))
        );
    }

    @When("agrega los productos {string} y {string} al carrito")
    public void agregaProductosAlCarrito(String producto1, String producto2) {
        theActorInTheSpotlight().attemptsTo(
                AddProducts.toCart(producto1, producto2)
        );
    }

    @When("visualiza el carrito")
    public void visualizaElCarrito() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(ProductsPage.ICONO_CARRITO)
        );

        theActorInTheSpotlight().should(
                seeThat(
                        WebElementQuestion.the(CheckoutPage.TITULO_PAGINA),
                        WebElementStateMatchers.containsText("Your Cart")),
                seeThat("Cantidad de productos en el carrito",
                        actor -> ITEMS_DEL_CARRITO.resolveAllFor(actor).size(),
                        equalTo(2)),
                seeThat("El carrito tiene productos",
                        actor -> !ITEMS_DEL_CARRITO.resolveAllFor(actor).isEmpty()
                )
        );
    }

    @When("completa la compra con nombre {string}, apellido {string} y codigo postal {string}")
    public void completaLaCompraConInfo(String nombre, String apellido, String codigoPostal) {
        theActorInTheSpotlight().attemptsTo(
                Click.on(CheckoutPage.BOTON_CHECKOUT),
                CompletePurchase.withInfo(nombre, apellido, codigoPostal)
        );

    }

    @Then("debe ver el mensaje de confirmación")
    public void debeVerElMensajeDeConfirmacion() {
        theActorInTheSpotlight().should(
                seeThat(
                        WebElementQuestion.the(CheckoutPage.TITULO_PAGINA),
                        WebElementStateMatchers.containsText("Checkout: Complete!")),
                seeThat(
                        WebElementQuestion.the(CheckoutPage.CABECERA_COMPLETADO),
                        WebElementStateMatchers.containsText("Thank you for your order!"))
        );

    }
}