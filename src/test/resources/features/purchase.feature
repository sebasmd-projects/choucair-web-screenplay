# language: es
@purchase
Característica: Compra completa en SauceDemo
  Como cliente de la tienda
  Quiero comprar productos de punta a punta
  Para recibir la confirmación de mi pedido

  Antecedentes:
    Dado que Ana inició sesión con el usuario "standard_user"

  @smoke
  Escenario: Compra de dos productos con confirmación del pedido
    Cuando Ana agrega al carrito los siguientes productos:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    Y Ana abre el carrito
    Entonces Ana ve en el carrito únicamente los productos seleccionados
    Cuando Ana inicia el checkout
    Y Ana registra sus datos de envío:
      | nombre | apellido | codigo_postal |
      | Ana    | Torres   | 110111        |
    Entonces Ana ve en el resumen el subtotal igual a la suma de los precios de los productos
    Cuando Ana finaliza la compra
    Entonces Ana ve el mensaje de confirmación "Thank you for your order!"

  Esquema del escenario: No se puede continuar el checkout con datos incompletos
    Cuando Ana agrega al carrito los siguientes productos:
      | Sauce Labs Onesie |
    Y Ana abre el carrito
    Y Ana inicia el checkout
    Y Ana registra sus datos de envío:
      | nombre   | apellido   | codigo_postal   |
      | <nombre> | <apellido> | <codigo_postal> |
    Entonces Ana ve el error de checkout "<mensaje>"

    Ejemplos:
      | nombre | apellido | codigo_postal | mensaje                    |
      |        | Torres   | 110111        | First Name is required     |
      | Ana    |          | 110111        | Last Name is required      |
      | Ana    | Torres   |               | Postal Code is required    |
