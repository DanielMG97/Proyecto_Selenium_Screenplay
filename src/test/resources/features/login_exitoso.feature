# language: es
@Login @LoginExitoso
Característica: Login en SauceDemo

  @Loginvalido
  Escenario: Login exitoso con usuario valido
    Dado que Daniel abre SauceDemo
    Cuando inicia sesion con usuario "standard_user" y clave "secret_sauce"
    Entonces debe ver la pagina de productos