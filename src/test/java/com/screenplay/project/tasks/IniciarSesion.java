package com.screenplay.project.tasks;

import com.screenplay.project.models.Usuario;
import com.screenplay.project.userinterface.SauceLoginPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IniciarSesion implements Task {

    private final Usuario usuario;

    public IniciarSesion(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    @Step("{0} inicia sesion con usuario #usuario.username")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(usuario.getUsername()).into(SauceLoginPage.INPUT_USERNAME),
                Enter.theValue(usuario.getPassword()).into(SauceLoginPage.INPUT_PASSWORD),
                Click.on(SauceLoginPage.BUTTON_LOGIN)
        );
    }

    public static IniciarSesion conCredenciales(Usuario usuario) {
        return instrumented(IniciarSesion.class, usuario);
    }
}
