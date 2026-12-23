package com.sofka.qa.screenplay;

import com.sofka.qa.model.Buyer;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static com.sofka.qa.screenplay.StoreUi.*;

public final class Shopping {
    private Shopping() {}

    public static Task openStore() {
        return Task.where("{0} abre la tienda DemoBlaze", Open.url(BASE_URL));
    }

    public static Task add(String product) {
        return Task.where("{0} agrega " + product + " al carrito",
                Open.url(BASE_URL),
                WaitUntil.the(StoreUi.product(product), isVisible()).forNoMoreThan(20).seconds(),
                Click.on(StoreUi.product(product)),
                WaitUntil.the(ADD, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(ADD),
                ConfirmedAlert.accept());
    }

    public static Task viewCart() {
        return Task.where("{0} visualiza el carrito", Click.on(CART),
                WaitUntil.the(PLACE_ORDER, isVisible()).forNoMoreThan(20).seconds());
    }

    public static Task completeOrder(Buyer buyer) {
        return Task.where("{0} completa el formulario y confirma la orden",
                Click.on(PLACE_ORDER),
                WaitUntil.the(NAME, isVisible()).forNoMoreThan(20).seconds(),
                Enter.theValue(buyer.name()).into(NAME),
                Enter.theValue(buyer.country()).into(COUNTRY),
                Enter.theValue(buyer.city()).into(CITY),
                Enter.theValue(buyer.card()).into(CARD),
                Enter.theValue(buyer.month()).into(MONTH),
                Enter.theValue(buyer.year()).into(YEAR),
                Click.on(BUY),
                WaitUntil.the(CONFIRMATION, isVisible()).forNoMoreThan(20).seconds());
    }
}
