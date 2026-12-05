
package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    // Campos del formulario de registro
    public static final Target NOMBRE =
            Target.the("campo nombre")
                    .located(By.name("customer.firstName"));

    public static final Target APELLIDO =
            Target.the("campo apellido")
                    .located(By.name("customer.lastName"));

    public static final Target DIRECCION =
            Target.the("campo dirección")
                    .located(By.name("customer.address.street"));

    public static final Target CIUDAD =
            Target.the("campo ciudad")
                    .located(By.name("customer.address.city"));

    public static final Target ESTADO =
            Target.the("campo estado")
                    .located(By.name("customer.address.state"));

    public static final Target CODIGO_POSTAL =
            Target.the("campo código postal")
                    .located(By.name("customer.address.zipCode"));

    public static final Target TELEFONO =
            Target.the("campo teléfono")
                    .located(By.name("customer.phoneNumber"));

    public static final Target SSN =
            Target.the("campo seguro social")
                    .located(By.name("customer.ssn"));

    public static final Target USUARIO =
            Target.the("campo usuario")
                    .located(By.name("customer.username"));

    public static final Target CLAVE =
            Target.the("campo contraseña")
                    .located(By.name("customer.password"));

    public static final Target CONFIRMACION =
            Target.the("campo confirmación de contraseña")
                    .located(By.name("repeatedPassword"));

    // Botón de registro
    public static final Target BOTON_REGISTRAR =
            Target.the("botón Register")
                    .located(By.cssSelector("input[value='Register']"));

    // Mensajes de validación
    public static final Target MENSAJES_ERROR =
            Target.the("mensajes de error")
                    .located(By.cssSelector("#rightPanel .error"));

    // Título de bienvenida
    public static final Target TITULO_BIENVENIDA =
            Target.the("título de bienvenida")
                    .located(By.cssSelector("#rightPanel h1"));

    // Mensaje de registro exitoso
    public static final Target MENSAJE_EXITO =
            Target.the("mensaje de registro exitoso")
                    .located(By.cssSelector("#rightPanel p"));

    private PaginaRegistro() {
    }
}
