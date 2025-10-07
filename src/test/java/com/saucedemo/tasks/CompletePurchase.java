package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.annotations.Step;
import com.saucedemo.ui.CheckoutPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CompletePurchase implements Task {

    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    public CompletePurchase(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigoPostal = codigoPostal;
    }

    public static CompletePurchase withInfo(String nombre, String apellido, String codigoPostal) {
        return instrumented(CompletePurchase.class, nombre, apellido, codigoPostal);
    }

    @Step("{0} completa la información de envío y finaliza la compra")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Rellenar formulario
                Enter.theValue(nombre).into(CheckoutPage.CAMPO_NOMBRE),
                Enter.theValue(apellido).into(CheckoutPage.CAMPO_APELLIDO),
                Enter.theValue(codigoPostal).into(CheckoutPage.CAMPO_CODIGO_POSTAL),
                Click.on(CheckoutPage.BOTON_CONTINUAR),

                // Finalizar
                Click.on(CheckoutPage.BOTON_FINALIZAR)
        );
    }
}