package com.sofka.qa.screenplay;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartContents implements Question<CartContents.Snapshot> {
    public record Line(String title, int price) {}
    public record Snapshot(List<Line> lines, int total) {}

    @Override
    public Snapshot answeredBy(Actor actor) {
        return new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), Duration.ofSeconds(25))
                .until(driver -> {
                    List<Line> lines = new ArrayList<>();
                    for (WebElement row : driver.findElements(StoreUi.CART_ROWS)) {
                        List<WebElement> cells = row.findElements(By.tagName("td"));
                        if (cells.size() < 3) return null;
                        String title = cells.get(1).getText().trim();
                        String price = cells.get(2).getText().trim();
                        if (title.isEmpty() || !price.matches("\\d+")) return null;
                        lines.add(new Line(title, Integer.parseInt(price)));
                    }
                    if (lines.size() < 2) return null;
                    String total = driver.findElement(StoreUi.CART_TOTAL).getText().trim();
                    if (!total.matches("\\d+")) return null;
                    int value = Integer.parseInt(total);
                    // El total se actualiza de forma asíncrona; se espera una lectura consistente.
                    if (value != lines.stream().mapToInt(Line::price).sum()) return null;
                    return new Snapshot(List.copyOf(lines), value);
                });
    }
}
