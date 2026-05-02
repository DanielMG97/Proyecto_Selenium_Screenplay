# language: es
@Carrito @Smoke
Característica: Gestión del carrito en SauceDemo

  @AgregarProducto
  Escenario: Agregar un producto al carrito
    Dado que Daniel abre SauceDemo
    Y inicia sesion con usuario "standard_user" y clave "secret_sauce"
    Cuando agrega el producto "Sauce Labs Backpack" al carrito
    Y navega al carrito
    Entonces debe ver 1 producto en el carrito
    Y debe ver el producto "Sauce Labs Backpack" en el carrito