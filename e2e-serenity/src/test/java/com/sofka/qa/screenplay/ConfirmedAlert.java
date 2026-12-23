package com.sofka.qa.screenplay;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.annotations.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.Assert.assertTrue;

public class ConfirmedAlert implements Interaction {
    public static ConfirmedAlert accept() {
        return Tasks.instrumented(ConfirmedAlert.class);
    }

    @Override
    @Step("{0} verifica la respuesta de agregado y acepta la alerta")
    public <T extends Actor> void performAs(T actor) {
        Alert alert = new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), Duration.ofSeconds(20))
                .until(ExpectedConditions.alertIsPresent());
        String message = alert.getText();
        alert.accept();
        assertTrue("Mensaje inesperado: " + message,
                message.toLowerCase(java.util.Locale.ROOT).contains("product added"));
    }
}
