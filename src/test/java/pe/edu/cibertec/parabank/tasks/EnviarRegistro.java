
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.BOTON_REGISTRAR;

public class EnviarRegistro {

    public static Performable formulario() {
        return Task.where("{0} envía el formulario de registro",
                Click.on(BOTON_REGISTRAR)
        );
    }

    private EnviarRegistro() {
    }
}
