package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsPage {

    public static Target botonAgregarProducto(String nombreProducto) {
        String idProducto = nombreProducto.toLowerCase()
                .replace(" ", "-");
        return Target.the("botón agregar " + nombreProducto)
                .located(By.cssSelector("[data-test='add-to-cart-" + idProducto + "']"));
    }

    public static final Target ICONO_CARRITO = Target.the("ícono del carrito de compras")
            .located(By.cssSelector("[data-test='shopping-cart-link']"));

    private ProductsPage() { }

}
