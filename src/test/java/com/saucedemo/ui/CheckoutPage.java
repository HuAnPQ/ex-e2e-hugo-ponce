package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutPage {

    // Carrito
    public static final Target TITULO_PAGINA = Target.the("título de la página")
            .located(By.cssSelector("[data-test='title']"));
    public static final Target ITEMS_DEL_CARRITO = Target.the("Items del carrito")
            .located(By.cssSelector("[data-test='inventory-item-name']"));
    public static final Target BOTON_CHECKOUT = Target.the("botón de checkout")
            .located(By.cssSelector("[data-test='checkout']"));

    // Información del Usuario
    public static final Target CAMPO_NOMBRE = Target.the("campo nombre")
            .located(By.cssSelector("[data-test='firstName']"));
    public static final Target CAMPO_APELLIDO = Target.the("campo apellido")
            .located(By.cssSelector("[data-test='lastName']"));
    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo código postal")
            .located(By.cssSelector("[data-test='postalCode']"));
    public static final Target BOTON_CONTINUAR = Target.the("botón continuar")
            .located(By.cssSelector("[data-test='continue']"));

    // Resumen de Compra
    public static final Target ETIQUETA_PAGO = Target.the("etiqueta de información de pago")
            .located(By.cssSelector("[data-test='payment-info-label']"));
    public static final Target ETIQUETA_TOTAL = Target.the("etiqueta de total de la orden")
            .located(By.cssSelector("[data-test='total-label']"));
    public static final Target BOTON_FINALIZAR = Target.the("botón finalizar compra")
            .located(By.cssSelector("[data-test='finish']"));

    // Confirmación
    public static final Target CABECERA_COMPLETADO = Target.the("cabecera de orden completada")
            .located(By.cssSelector("[data-test='complete-header']"));

    private CheckoutPage() { }

}
