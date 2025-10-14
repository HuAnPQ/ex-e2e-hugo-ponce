package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.annotations.Step;
import com.saucedemo.ui.ProductsPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AddProducts implements Task {

    private final String producto1;
    private final String producto2;

    public AddProducts(String producto1, String producto2) {
        this.producto1 = producto1;
        this.producto2 = producto2;
    }

    public static AddProducts toCart(String producto1, String producto2) {
        return instrumented(AddProducts.class, producto1, producto2);
    }

    @Step("{0} agrega los productos #producto1 y #producto2 al carrito")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductsPage.botonAgregarProducto(producto1)),
                Click.on(ProductsPage.botonAgregarProducto(producto2))
        );
    }

}
