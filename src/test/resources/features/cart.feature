# language: es
@cart
Característica: Gestión del carrito de compras
  Como cliente de la tienda
  Quiero agregar, eliminar y ordenar productos
  Para controlar lo que voy a comprar

  Antecedentes:
    Dado que Ana inició sesión con el usuario "standard_user"

  @smoke
  Escenario: Agregar productos actualiza el contador del carrito
    Cuando Ana agrega al carrito el producto "Sauce Labs Backpack"
    Y Ana agrega al carrito el producto "Sauce Labs Bolt T-Shirt"
    Entonces Ana ve el contador del carrito con 2 productos

  Escenario: Eliminar un producto desde el catálogo actualiza el contador
    Cuando Ana agrega al carrito el producto "Sauce Labs Backpack"
    Y Ana agrega al carrito el producto "Sauce Labs Bike Light"
    Y Ana elimina del catálogo el producto "Sauce Labs Backpack"
    Entonces Ana ve el contador del carrito con 1 producto

  Escenario: Eliminar un producto desde el carrito deja solo el restante
    Cuando Ana agrega al carrito el producto "Sauce Labs Fleece Jacket"
    Y Ana agrega al carrito el producto "Sauce Labs Onesie"
    Y Ana abre el carrito de compras
    Y Ana elimina del carrito el producto "Sauce Labs Fleece Jacket"
    Entonces Ana ve en el carrito solamente el producto "Sauce Labs Onesie"
    Y Ana ve el contador del carrito con 1 producto

  Escenario: Eliminar el único producto deja el carrito vacío
    Cuando Ana agrega al carrito el producto "Sauce Labs Onesie"
    Y Ana elimina del catálogo el producto "Sauce Labs Onesie"
    Entonces Ana no ve contador en el carrito

  @smoke
  Esquema del escenario: Ordenar el catálogo por precio
    Cuando Ana ordena los productos por "<criterio>"
    Entonces Ana ve los productos ordenados por precio de forma <sentido>

    Ejemplos:
      | criterio                | sentido     |
      | precio de menor a mayor | ascendente  |
      | precio de mayor a menor | descendente |
