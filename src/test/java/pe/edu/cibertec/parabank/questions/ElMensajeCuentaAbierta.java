package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;

public class ElMensajeCuentaAbierta {

    public static Question<String> visible() {
        return actor -> PaginaCuentas.MENSAJE_CUENTA_ABIERTA
                .resolveFor(actor)
                .waitUntilVisible()
                .getText()
                .trim();
    }

    private ElMensajeCuentaAbierta() {
    }
}