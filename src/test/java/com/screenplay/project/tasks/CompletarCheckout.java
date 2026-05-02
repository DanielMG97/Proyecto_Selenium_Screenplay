package com.screenplay.project.tasks;

import com.screenplay.project.models.DatosCheckout;
import com.screenplay.project.userinterface.CartPage;
import com.screenplay.project.userinterface.CheckoutInformationPage;
import com.screenplay.project.userinterface.CheckoutOverviewPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CompletarCheckout implements Task {

    private final DatosCheckout datos;

    public CompletarCheckout(DatosCheckout datos) {
        this.datos = datos;
    }

    @Override
    @Step("{0} completa el checkout")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.BUTTON_CHECKOUT),
                Enter.theValue(datos.getFirstName()).into(CheckoutInformationPage.INPUT_FIRST_NAME),
                Enter.theValue(datos.getLastName()).into(CheckoutInformationPage.INPUT_LAST_NAME),
                Enter.theValue(datos.getPostalCode()).into(CheckoutInformationPage.INPUT_POSTAL_CODE),
                Click.on(CheckoutInformationPage.BUTTON_CONTINUE),
                Click.on(CheckoutOverviewPage.BUTTON_FINISH)
        );
    }

    public static CompletarCheckout conDatos(DatosCheckout datos) {
        return instrumented(CompletarCheckout.class, datos);
    }
}
