
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

public class ElMensajeValidacion {

    public static Question<String> visible() {
        return Question.about("el mensaje de validación")
                .answeredBy(actor ->
                        PaginaRegistro.MENSAJES_ERROR
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                                .trim()
                );
    }

    private ElMensajeValidacion() {
    }
}
