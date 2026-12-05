
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.ElSaldoCuenta;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class GuardarSaldoInicial {

    public static Performable enMemoria() {
        return Task.where("{0} guarda el saldo inicial de la nueva cuenta",

                actor -> {
                    String nuevaCuenta = actor.recall(
                            ClavesMemoria.NUEVA_CUENTA
                    );

                    actor.attemptsTo(
                            Click.on(PaginaCuentas.ENLACE_RESUMEN_CUENTAS),

                            WaitUntil.the(
                                    PaginaCuentas.SALDO_CUENTA.of(nuevaCuenta),
                                    isVisible()
                            ).forNoMoreThan(10).seconds()
                    );

                    String saldo = ElSaldoCuenta.de(nuevaCuenta)
                            .answeredBy(actor);

                    actor.remember(
                            ClavesMemoria.SALDO_INICIAL,
                            saldo
                    );

                    System.out.println("Saldo inicial de la nueva cuenta: " + saldo);
                }
        );
    }

    private GuardarSaldoInicial() {
    }
}
