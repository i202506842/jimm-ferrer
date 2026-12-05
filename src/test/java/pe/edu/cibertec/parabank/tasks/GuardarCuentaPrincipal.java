
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.ElNumeroCuentaPrincipal;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class GuardarCuentaPrincipal {

    public static Performable enMemoria() {
        return Task.where("{0} guarda su cuenta principal",

                actor -> {
                    actor.attemptsTo(
                            Click.on(PaginaCuentas.ENLACE_RESUMEN_CUENTAS),

                            WaitUntil.the(
                                    PaginaCuentas.NUMERO_CUENTA_PRINCIPAL,
                                    isVisible()
                            ).forNoMoreThan(10).seconds()
                    );

                    String cuenta = ElNumeroCuentaPrincipal.visible()
                            .answeredBy(actor);

                    actor.remember(
                            ClavesMemoria.CUENTA_PRINCIPAL,
                            cuenta
                    );

                    System.out.println("Cuenta principal: " + cuenta);
                }
        );
    }

    private GuardarCuentaPrincipal() {
    }
}
