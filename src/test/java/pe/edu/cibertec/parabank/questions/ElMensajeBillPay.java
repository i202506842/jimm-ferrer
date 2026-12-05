
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaBillPay;

public class ElMensajeBillPay {

    public static Question<String> visible() {

        return actor -> PaginaBillPay.MENSAJE_RESULTADO
                .resolveFor(actor)
                .waitUntilVisible()
                .getText()
                .trim();
    }

    private ElMensajeBillPay() {
    }
}
