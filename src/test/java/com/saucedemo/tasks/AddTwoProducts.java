package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.annotations.Step;
import com.saucedemo.ui.ProductsPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AddTwoProducts implements Task {

    public static AddTwoProducts toCart() {
        return instrumented(AddTwoProducts.class);
    }

    @Step("{0} agrega la mochila y la luz de bicicleta al carrito")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductsPage.BOTON_ADD_TO_CART_BACKPACK),
                Click.on(ProductsPage.BOTON_ADD_TO_CART_BIKE_LIGHT)
        );
    }

}
