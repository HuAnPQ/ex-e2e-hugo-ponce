package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target CAMPO_USUARIO = Target.the("campo de usuario")
            .located(By.cssSelector("[data-test='username']"));
    public static final Target CAMPO_PASSWORD = Target.the("campo de contraseña")
            .located(By.cssSelector("[data-test='password']"));
    public static final Target BOTON_LOGIN = Target.the("botón de login")
            .located(By.cssSelector("[data-test='login-button']"));

    private LoginPage() {
    }

}
