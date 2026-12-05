
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;

public class ElNumeroNuevaCuenta {

    public static Question<String> visible() {
        return actor -> PaginaCuentas.NUMERO_NUEVA_CUENTA
                .resolveFor(actor)
                .waitUntilVisible()
                .getText()
                .trim();
    }

    private ElNumeroNuevaCuenta() {
    }
}
