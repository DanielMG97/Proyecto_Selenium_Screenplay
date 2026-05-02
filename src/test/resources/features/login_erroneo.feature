# language: es
  @Login @LoginErroneo
Característica: Login en SauceDemo

    @Logininvalido
  Escenario: Login erroneo con usuario incorrecto
    Dado que Daniel abre SauceDemo
    Cuando inicia sesion con usuario "usuario_invalido" y clave "secret_sauce"
    Entonces debe ver salir la alerta de error "Epic sadface: Username and password do not match any user in this service"