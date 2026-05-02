package com.screenplay.project.questions;

import com.screenplay.project.userinterface.ProductsPage;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.List;

public class CantidadItemsCarrito implements Question<Integer> {

    @Override
    public Integer answeredBy(Actor actor) {
        List<WebElementFacade> badges = ProductsPage.CART_BADGE.resolveAllFor(actor);
        if (badges.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(badges.get(0).getText().trim());
    }

    public static CantidadItemsCarrito actual() {
        return new CantidadItemsCarrito();
    }
}
