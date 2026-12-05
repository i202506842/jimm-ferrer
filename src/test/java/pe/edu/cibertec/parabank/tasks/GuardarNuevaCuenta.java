
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.parabank.questions.ElNumeroNuevaCuenta;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

public class GuardarNuevaCuenta {

    public static Performable enMemoria() {
        return Task.where("{0} guarda el número de la nueva cuenta",

                actor -> {
                    String numero = ElNumeroNuevaCuenta.visible()
                            .answeredBy(actor);

                    actor.remember(
                            ClavesMemoria.NUEVA_CUENTA,
                            numero
                    );

                    System.out.println("Nueva cuenta: " + numero);
                }
        );
    }

    private GuardarNuevaCuenta() {
    }
}
