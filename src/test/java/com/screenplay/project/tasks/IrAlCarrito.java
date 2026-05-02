package com.screenplay.project.tasks;

import com.screenplay.project.userinterface.ProductsPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IrAlCarrito implements Task {

    @Override
    @Step("{0} navega al carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductsPage.BUTTON_CART)
        );
    }

    public static IrAlCarrito ahora() {
        return instrumented(IrAlCarrito.class);
    }
}
