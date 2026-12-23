# language: es
@e2e @compra
Característica: Compra de productos en DemoBlaze
  Como cliente de la tienda virtual
  Quiero agregar productos y completar una compra
  Para recibir una confirmación con el importe correcto

  Escenario: Comprar dos productos distintos
    Dado que el comprador ingresa a DemoBlaze
    Cuando agrega el producto "Samsung galaxy s6" al carrito
    Y agrega el producto "Nokia lumia 1520" al carrito
    Y visualiza el carrito
    Entonces el carrito contiene exactamente "Samsung galaxy s6" y "Nokia lumia 1520" con un total correcto
    Cuando completa y confirma la orden con los datos de prueba
      | nombre          | pais | ciudad | tarjeta          | mes | anio |
      | Richard QA Test | Peru | Lima   | 4111111111111111  | 12  | 2030 |
    Entonces la compra se confirma con el identificador de orden, nombre e importe correctos
