package com.saucedemo.tasks;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.annotations.Step;
import com.saucedemo.ui.LoginPage;
import net.thucydides.model.util.EnvironmentVariables;

import static com.saucedemo.utils.Constants.WEB_URL;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class Login implements Task {

    private final String usuario;
    private final String clave;
    private static EnvironmentVariables environmentVariables;

    public Login(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static Login withCredentials(String usuario, String clave) {
        return instrumented(Login.class, usuario, clave);
    }

    @Step("se autentica como cliente")
    @Override
    public <T extends Actor> void performAs(T actor) {
        String urlBase = EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(WEB_URL);
        actor.attemptsTo(
                Open.url(urlBase),
                Enter.theValue(usuario).into(LoginPage.CAMPO_USUARIO),
                Enter.theValue(clave).into(LoginPage.CAMPO_PASSWORD),
                Click.on(LoginPage.BOTON_LOGIN)
        );
    }

}
