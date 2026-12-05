
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ElMensajeTransferencia {

    private static final Target MENSAJE =
            Target.the("mensaje de confirmación de transferencia")
                    .located(By.id("showResult"));

    public static Question<String> visible() {
        return actor -> MENSAJE.resolveFor(actor)
                .waitUntilVisible()
                .getText()
                .trim();
    }

    private ElMensajeTransferencia() {
    }
}
