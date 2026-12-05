
@pagos
Feature: Pago de servicios mediante Bill Pay

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario Outline: Realizar el pago exitoso de un servicio
    When paga un servicio con los siguientes datos:
      | nombre          | <beneficiario> |
      | direccion       | Av. Principal  |
      | ciudad          | Lima           |
      | estado          | Lima           |
      | codigoPostal    | 15001          |
      | telefono        | 999888777      |
      | cuenta          | 123456789      |
      | verificarCuenta | 123456789      |
      | monto           | <monto>        |
    Then debería ver el título "Bill Payment Complete"
    And debería ver la confirmación del pago al beneficiario "<beneficiario>" por "<monto>"

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: Verificar que las cuentas ingresadas coincidan
    When intenta pagar un servicio con cuentas diferentes:
      | nombre          | Beneficiario Prueba |
      | direccion       | Av. Principal       |
      | ciudad          | Lima                |
      | estado          | Lima                |
      | codigoPostal    | 15001               |
      | telefono        | 999888777           |
      | cuenta          | 123456789           |
      | verificarCuenta | 987654321           |
      | monto           | 50                  |
    Then debería ver el error de cuentas diferentes
