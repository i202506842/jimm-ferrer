
package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCuentas {
    public static final Target NUMERO_CUENTA_PRINCIPAL =
            Target.the("número de la cuenta principal")
                    .located(By.cssSelector("#accountTable tbody tr:nth-child(1) td:nth-child(1) a"));

    public static final Target ENLACE_ABRIR_CUENTA =
            Target.the("enlace para abrir una nueva cuenta")
                    .located(By.linkText("Open New Account"));

    public static final Target TIPO_CUENTA =
            Target.the("tipo de cuenta")
                    .located(By.id("type"));

    public static final Target CUENTA_ORIGEN =
            Target.the("cuenta de origen")
                    .located(By.id("fromAccountId"));

    public static final Target BOTON_ABRIR_CUENTA =
            Target.the("botón para abrir una nueva cuenta")
                    .located(By.cssSelector("input[value='Open New Account']"));
    public static final Target ENLACE_RESUMEN_CUENTAS =
            Target.the("enlace al resumen de cuentas")
                    .located(By.linkText("Accounts Overview"));

    public static final Target MENSAJE_CUENTA_ABIERTA =
            Target.the("mensaje de cuenta abierta")
                    .located(By.id("openAccountResult"));

    public static final Target NUMERO_NUEVA_CUENTA =
            Target.the("número de la nueva cuenta")
                    .located(By.id("newAccountId"));
    public static final Target SALDO_CUENTA =
            Target.the("saldo de una cuenta")
                    .locatedBy("//table[@id='accountTable']//tr[td[1]/a[normalize-space()='{0}']]/td[2]");

    private PaginaCuentas() {
    }
}
