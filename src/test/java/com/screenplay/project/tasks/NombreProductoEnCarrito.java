package com.screenplay.project.tasks;

import com.screenplay.project.userinterface.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class NombreProductoEnCarrito  implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CartPage.ITEM_NAME).answeredBy(actor);
    }

    public static NombreProductoEnCarrito visible() {
        return new NombreProductoEnCarrito();
    }
}
