package com.sofka.qa.steps;

import com.sofka.qa.model.Buyer;
import com.sofka.qa.screenplay.CartContents;
import com.sofka.qa.screenplay.Shopping;
import com.sofka.qa.screenplay.StoreUi;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.questions.Text;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static org.junit.Assert.*;

public class PurchaseSteps {
    private Actor buyer;
    private int cartTotal;
    private String buyerName;

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        buyer = OnStage.theActorCalled("Comprador");
    }

    @Dado("que el comprador ingresa a DemoBlaze")
    public void openStore() {
        buyer.attemptsTo(Shopping.openStore());
    }

    @Cuando("agrega el producto {string} al carrito")
    public void addProduct(String product) {
        buyer.attemptsTo(Shopping.add(product));
    }

    @Cuando("visualiza el carrito")
    public void viewCart() {
        buyer.attemptsTo(Shopping.viewCart());
    }

    @Entonces("el carrito contiene exactamente {string} y {string} con un total correcto")
    public void validateCart(String product1, String product2) {
        CartContents.Snapshot cart = buyer.asksFor(new CartContents());
        List<String> names = cart.lines().stream().map(CartContents.Line::title).toList();
        assertEquals("Cantidad de productos", 2, names.size());
        assertTrue("Los productos del carrito no coinciden: " + names,
                names.containsAll(List.of(product1, product2)));
        assertTrue("Precios positivos", cart.lines().stream().allMatch(line -> line.price() > 0));
        assertEquals("Total del carrito", cart.lines().stream().mapToInt(CartContents.Line::price).sum(), cart.total());
        cartTotal = cart.total();
    }

    @Cuando("completa y confirma la orden con los datos de prueba")
    public void checkout(DataTable table) {
        Map<String, String> row = table.asMaps(String.class, String.class).get(0);
        Buyer data = new Buyer(row.get("nombre"), row.get("pais"), row.get("ciudad"),
                row.get("tarjeta"), row.get("mes"), row.get("anio"));
        buyerName = data.name();
        buyer.attemptsTo(Shopping.completeOrder(data));
    }

    @Entonces("la compra se confirma con el identificador de orden, nombre e importe correctos")
    public void validateConfirmation() {
        String title = buyer.asksFor(Text.of(StoreUi.CONFIRMATION));
        assertEquals("Mensaje de confirmación", "Thank you for your purchase!", title.trim());
        String receipt = buyer.asksFor(Text.of(StoreUi.RECEIPT));
        Matcher id = Pattern.compile("(?i)Id:\\s*(\\d+)").matcher(receipt);
        assertTrue("No se encontró el identificador de orden", id.find());
        Matcher amount = Pattern.compile("(?i)Amount:\\s*(\\d+)").matcher(receipt);
        assertTrue("No se encontró el importe en la orden", amount.find());
        assertEquals("Importe de la orden", cartTotal, Integer.parseInt(amount.group(1)));
        assertTrue("Nombre incorrecto en el recibo", receipt.contains("Name: " + buyerName));
    }

    @After
    public void tearDown() {
        OnStage.drawTheCurtain();
    }
}
