package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsPage {

    public static final Target BOTON_ADD_TO_CART_BACKPACK = Target.the("botón agregar mochila")
            .located(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']"));
    public static final Target BOTON_ADD_TO_CART_BIKE_LIGHT = Target.the("botón agregar luz de bicicleta")
            .located(By.cssSelector("[data-test='add-to-cart-sauce-labs-bike-light']"));
    public static final Target ICONO_CARRITO = Target.the("ícono del carrito de compras")
            .located(By.cssSelector("[data-test='shopping-cart-link']"));

    private ProductsPage() { }

}
