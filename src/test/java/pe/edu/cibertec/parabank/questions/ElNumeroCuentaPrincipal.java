
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;

public class ElNumeroCuentaPrincipal {

    public static Question<String> visible() {
        return actor -> Text.of(PaginaCuentas.NUMERO_CUENTA_PRINCIPAL)
                .answeredBy(actor).trim();
    }

    private ElNumeroCuentaPrincipal() {
    }
}
