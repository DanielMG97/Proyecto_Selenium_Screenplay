package com.screenplay.project.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AgregarProductoPorNombre implements Task {

    private final String nombreProducto;

    public AgregarProductoPorNombre(String nombreProducto){
        this.nombreProducto=nombreProducto;
    }

    public <T extends Actor> void performAs(T actor){
        String idNormalizado = nombreProducto.toLowerCase()
                .replace(" ", "-");
        Target botonAgregar = Target.the("boton agregar " + nombreProducto)
                .located(By.id("add-to-cart-" + idNormalizado));

        actor.attemptsTo(Click.on(botonAgregar));
    }

    public static AgregarProductoPorNombre llamado(String nombreProducto){
        return  instrumented(AgregarProductoPorNombre.class, nombreProducto);
    }
}
