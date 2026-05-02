package com.screenplay.project.stepdefinitions;

import com.screenplay.project.models.Usuario;
import com.screenplay.project.questions.CantidadItemsCarrito;
import com.screenplay.project.tasks.*;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CarritoStepDefinition {



    @Cuando("agrega el producto {string} al carrito")
    public void agregaElProductoAlCarrito(String nombreProducto) {
        net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarProductoPorNombre.llamado(nombreProducto)
        );
    }

    @Cuando("navega al carrito")
    public void navegaAlCarrito() {
        net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight().attemptsTo(
                IrAlCarrito.ahora()
        );
    }

    @Entonces("debe ver {int} producto en el carrito")
    public void debeVerCantidadProductoEnCarrito(int cantidadEsperada) {
        net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight().should(
                seeThat(CantidadItemsCarrito.actual(), equalTo(cantidadEsperada))
        );
    }


    @Entonces("debe ver el producto {string} en el carrito")
    public void debeVerElProductoEnElCarrito(String nombreEsperado) {
        net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight().should(
                seeThat(NombreProductoEnCarrito.visible(), equalTo(nombreEsperado))
        );
    }
}
