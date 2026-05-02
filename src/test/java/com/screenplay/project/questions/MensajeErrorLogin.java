package com.screenplay.project.questions;

import com.screenplay.project.userinterface.SauceLoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class MensajeErrorLogin implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(SauceLoginPage.LABEL_ERROR).answeredBy(actor);
    }

    public static MensajeErrorLogin visible() {
        return new MensajeErrorLogin();
    }
}
