package com.screenplay.project.tasks;

import com.screenplay.project.userinterface.SauceLoginPage;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AbrirSauceDemo implements Task {

    @Override
    @Step("{0} abre SauceDemo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.browserOn().the(SauceLoginPage.class));
    }

    public static AbrirSauceDemo abrirAplicacion() {
        return instrumented(AbrirSauceDemo.class);
    }

}

