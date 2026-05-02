package com.screenplay.project.questions;

import com.screenplay.project.userinterface.CheckoutCompletePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class MensajeCompraExitosa implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CheckoutCompletePage.LABEL_THANK_YOU).answeredBy(actor);
    }

    public static MensajeCompraExitosa visible() {
        return new MensajeCompraExitosa();
    }
}
