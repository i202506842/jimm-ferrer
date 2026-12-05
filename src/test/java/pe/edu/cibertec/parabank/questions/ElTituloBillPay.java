
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaBillPay;

public class ElTituloBillPay {

    public static Question<String> visible() {

        return actor -> PaginaBillPay.TITULO_RESULTADO
                .resolveFor(actor)
                .waitUntilVisible()
                .getText()
                .trim();
    }

    private ElTituloBillPay() {
    }
}
