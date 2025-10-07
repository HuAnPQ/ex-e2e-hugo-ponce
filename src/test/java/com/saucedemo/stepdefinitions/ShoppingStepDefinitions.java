package com.saucedemo.stepdefinitions;

import com.saucedemo.tasks.AddTwoProducts;
import com.saucedemo.tasks.CompletePurchase;
import com.saucedemo.tasks.Login;
import com.saucedemo.ui.CheckoutPage;
import com.saucedemo.ui.ProductsPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.questions.WebElementQuestion;
import net.serenitybdd.annotations.Managed;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

import static com.saucedemo.utils.Constants.*;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ShoppingStepDefinitions {

    @Managed(driver = "chrome")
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

    @When("agrega dos productos al carrito")
    public void agregaDosProductosAlCarrito() {
        theActorInTheSpotlight().attemptsTo(
                AddTwoProducts.toCart()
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
                seeThat(
                        WebElementQuestion.the(CheckoutPage.NOMBRE_PRODUCTO_BACKPACK),
                        WebElementStateMatchers.containsText("Sauce Labs Backpack")),
                seeThat(
                        WebElementQuestion.the(CheckoutPage.NOMBRE_PRODUCTO_BIKE_LIGHT),
                        WebElementStateMatchers.containsText("Sauce Labs Bike Light"))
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