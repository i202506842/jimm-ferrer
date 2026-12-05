
package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaTransferencia {

    public static final Target ENLACE_TRANSFERENCIA =
            Target.the("enlace de transferencia")
                    .located(By.linkText("Transfer Funds"));

    public static final Target MONTO =
            Target.the("monto de la transferencia")
                    .located(By.id("amount"));

    public static final Target CUENTA_ORIGEN =
            Target.the("cuenta de origen")
                    .located(By.id("fromAccountId"));

    public static final Target CUENTA_DESTINO =
            Target.the("cuenta de destino")
                    .located(By.id("toAccountId"));

    public static final Target BOTON_TRANSFERIR =
            Target.the("botón transferir")
                    .located(By.cssSelector("input[value='Transfer']"));

    private PaginaTransferencia() {
    }
}
