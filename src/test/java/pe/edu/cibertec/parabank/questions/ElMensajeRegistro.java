
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;

public class ElMensajeRegistro {

    public static Question<String> visible() {
        return Question.about("el mensaje de registro exitoso")
                .answeredBy(actor ->
                        PaginaRegistro.MENSAJE_EXITO
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                                .trim()
                );
    }

    private ElMensajeRegistro() {
    }
}
