package com.sofka.qa.screenplay;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class StoreUi {
    private StoreUi() {}

    public static final String BASE_URL = "https://www.demoblaze.com/";
    public static final Target ADD = Target.the("agregar al carrito").located(By.linkText("Add to cart"));
    public static final Target CART = Target.the("enlace al carrito").located(By.id("cartur"));
    public static final Target PLACE_ORDER = Target.the("abrir orden").located(By.xpath("//button[normalize-space()='Place Order']"));
    public static final Target NAME = Target.the("nombre del comprador").located(By.id("name"));
    public static final Target COUNTRY = Target.the("país").located(By.id("country"));
    public static final Target CITY = Target.the("ciudad").located(By.id("city"));
    public static final Target CARD = Target.the("tarjeta ficticia").located(By.id("card"));
    public static final Target MONTH = Target.the("mes").located(By.id("month"));
    public static final Target YEAR = Target.the("año").located(By.id("year"));
    public static final Target BUY = Target.the("confirmar compra").located(By.xpath("//button[normalize-space()='Purchase']"));
    public static final Target CONFIRMATION = Target.the("mensaje de compra exitosa")
        .located(By.cssSelector(".sweet-alert h2"));
    public static final Target RECEIPT = Target.the("detalle de la orden")
        .located(By.cssSelector(".sweet-alert p"));
    public static final By CART_ROWS = By.cssSelector("#tbodyid tr");
    public static final By CART_TOTAL = By.id("totalp");

    public static Target product(String product) {
        return Target.the("producto " + product).located(By.linkText(product));
    }
}
