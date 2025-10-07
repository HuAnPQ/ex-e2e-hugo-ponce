package com.saucedemo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import com.saucedemo.ui.CheckoutPage;

public class TheConfirmationMessage implements Question<String> {

    public static TheConfirmationMessage is() {
        return new TheConfirmationMessage();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CheckoutPage.CABECERA_COMPLETADO).answeredBy(actor);
    }
}