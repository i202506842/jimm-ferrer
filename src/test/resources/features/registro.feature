
@registro
Feature: Registro de nuevos clientes en ParaBank

  Background:
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse

  @smoke
  Scenario: Registrar un cliente exitosamente
    When completa el formulario de registro con estos datos:
      | nombre       | Ana             |
      | apellido     | Torres          |
      | direccion    | Av. Peru 123    |
      | ciudad       | Lima            |
      | estado       | Lima            |
      | codigoPostal | 15001           |
      | telefono     | 999111222       |
      | ssn          | 123-45-6789     |
      | usuario      |                 |
      | clave        | Segura123       |
      | confirmacion | Segura123       |
    And envía el formulario de registro
    Then ve el título de bienvenida del usuario registrado
    And ve el mensaje "Your account was created successfully. You are now logged in."

  @validaciones
  Scenario Outline: Validar los campos obligatorios del registro
    When completa el formulario de registro con estos datos:
      | nombre       | <nombre>        |
      | apellido     | Torres          |
      | direccion    | Av. Peru 123    |
      | ciudad       | Lima            |
      | estado       | Lima            |
      | codigoPostal | 15001           |
      | telefono     | 999111222       |
      | ssn          | <ssn>           |
      | usuario      | usuario_validacion |
      | clave        | Segura123       |
      | confirmacion | <confirmacion>  |
    And envía el formulario de registro
    Then ve el mensaje de validación "<mensaje>"

    Examples:
      | nombre | ssn         | confirmacion | mensaje                              |
      |        | 123-45-6789 | Segura123    | First name is required.              |
      | Ana    |             | Segura123    | Social Security Number is required.  |
      | Ana    | 123-45-6789 | OtraClave123 | Passwords did not match.             |
