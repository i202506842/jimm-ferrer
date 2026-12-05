
package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaBillPay {

    public static final Target ENLACE_BILL_PAY =
            Target.the("enlace Bill Pay")
                    .located(By.linkText("Bill Pay"));

    public static final Target NOMBRE =
            Target.the("nombre del beneficiario")
                    .located(By.name("payee.name"));

    public static final Target DIRECCION =
            Target.the("dirección del beneficiario")
                    .located(By.name("payee.address.street"));

    public static final Target CIUDAD =
            Target.the("ciudad del beneficiario")
                    .located(By.name("payee.address.city"));

    public static final Target ESTADO =
            Target.the("estado del beneficiario")
                    .located(By.name("payee.address.state"));

    public static final Target CODIGO_POSTAL =
            Target.the("código postal")
                    .located(By.name("payee.address.zipCode"));

    public static final Target TELEFONO =
            Target.the("teléfono del beneficiario")
                    .located(By.name("payee.phoneNumber"));

    public static final Target CUENTA =
            Target.the("número de cuenta del beneficiario")
                    .located(By.name("payee.accountNumber"));

    public static final Target VERIFICAR_CUENTA =
            Target.the("verificación de cuenta")
                    .located(By.name("verifyAccount"));

    public static final Target MONTO =
            Target.the("monto del pago")
                    .located(By.name("amount"));

    public static final Target CUENTA_ORIGEN =
            Target.the("cuenta principal para realizar el pago")
                    .located(By.name("fromAccountId"));

    public static final Target BOTON_ENVIAR =
            Target.the("botón Send Payment")
                    .located(By.cssSelector(
                            "#billpayForm input[type='button']"
                    ));

    public static final Target TITULO_RESULTADO =
            Target.the("título de confirmación del pago")
                    .located(By.cssSelector("#billpayResult h1"));

    public static final Target MENSAJE_RESULTADO =
            Target.the("mensaje de confirmación del pago")
                    .located(By.cssSelector(
                            "#billpayResult p:first-of-type"
                    ));

    public static final Target ERROR_CUENTAS =
            Target.the("mensaje de cuentas que no coinciden")
                    .located(By.id(
                            "validationModel-verifyAccount-mismatch"
                    ));

    private PaginaBillPay() {
    }
}
