package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class TransferirFondos {

    public static Performable monto(String monto) {

        return Task.where("{0} transfiere dinero a la nueva cuenta",

                actor -> {

                    String cuentaPrincipal = actor.recall(
                            ClavesMemoria.CUENTA_PRINCIPAL
                    );

                    String nuevaCuenta = actor.recall(
                            ClavesMemoria.NUEVA_CUENTA
                    );

                    actor.attemptsTo(

                            // Guardar el saldo antes de transferir
                            GuardarSaldoInicial.enMemoria(),

                            Click.on(PaginaTransferencia.ENLACE_TRANSFERENCIA),

                            WaitUntil.the(
                                    PaginaTransferencia.MONTO,
                                    isVisible()
                            ).forNoMoreThan(10).seconds(),

                            Enter.theValue(monto)
                                    .into(PaginaTransferencia.MONTO),

                            SelectFromOptions.byValue(cuentaPrincipal)
                                    .from(PaginaTransferencia.CUENTA_ORIGEN),

                            SelectFromOptions.byValue(nuevaCuenta)
                                    .from(PaginaTransferencia.CUENTA_DESTINO),

                            Click.on(PaginaTransferencia.BOTON_TRANSFERIR)
                    );
                }
        );
    }

    private TransferirFondos() {
    }
}