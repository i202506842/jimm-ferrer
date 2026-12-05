package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ElDetalleTransferencia {

    private static final Target DETALLE =
            Target.the("detalle de la transferencia")
                    .located(By.cssSelector("#showResult p"));

    public static Question<String> visible() {

        return actor -> DETALLE
                .resolveFor(actor)
                .waitUntilVisible()
                .getText()
                .trim();
    }

    private ElDetalleTransferencia() {
    }
}