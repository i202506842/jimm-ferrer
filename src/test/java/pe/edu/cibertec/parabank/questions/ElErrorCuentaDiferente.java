
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaBillPay;

public class ElErrorCuentaDiferente {

    public static Question<String> visible() {

        return actor -> PaginaBillPay.ERROR_CUENTAS
                .resolveFor(actor)
                .waitUntilVisible()
                .getText()
                .trim();
    }

    private ElErrorCuentaDiferente() {
    }
}
