package com.screenplay.project.stepdefinitions;

import com.screenplay.project.models.Usuario;
import com.screenplay.project.questions.MensajeErrorLogin;
import com.screenplay.project.questions.TituloPagina;
import com.screenplay.project.tasks.AbrirSauceDemo;
import com.screenplay.project.tasks.IniciarSesion;
import com.screenplay.project.userinterface.ProductsPage;
import com.screenplay.project.userinterface.SauceLoginPage;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinition {

    @Before
    public void prepararEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que {word} abre SauceDemo")
    public void queActorAbreSauceDemo(String actor) {
        OnStage.theActorCalled(actor).wasAbleTo(
                AbrirSauceDemo.abrirAplicacion()
        );
    }

    @Cuando("inicia sesion con usuario {string} y clave {string}")
    public void iniciaSesionConUsuarioYClave(String usuario, String clave) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(new Usuario(usuario, clave))
        );
    }

    @Entonces("debe ver la pagina de productos")
    public void debeVerLaPaginaDeProductos() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TituloPagina.de(ProductsPage.TITLE_PRODUCTS), equalTo("Products"))
        );


    }

    @Entonces("debe ver salir la alerta de error {string}")
    public void debeVerLaAlerta(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(seeThat(MensajeErrorLogin.visible(), equalTo(mensajeEsperado))
        );


    }
}
