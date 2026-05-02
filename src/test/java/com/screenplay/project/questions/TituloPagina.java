package com.screenplay.project.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class TituloPagina implements Question<String> {

    private final Target titulo;

    public TituloPagina(Target titulo) {
        this.titulo = titulo;
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(titulo).answeredBy(actor);
    }

    public static TituloPagina de(Target titulo) {
        return new TituloPagina(titulo);
    }
}
