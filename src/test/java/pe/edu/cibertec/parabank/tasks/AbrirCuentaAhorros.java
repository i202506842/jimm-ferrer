package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AbrirCuentaAhorros {

    public static Performable nuevaCuenta() {

        return Task.where("{0} abre una nueva cuenta de ahorros",

                actor -> {

                    String cuentaPrincipal = actor.recall(
                            ClavesMemoria.CUENTA_PRINCIPAL
                    );

                    actor.attemptsTo(

                            Click.on(PaginaCuentas.ENLACE_ABRIR_CUENTA),

                            WaitUntil.the(
                                    PaginaCuentas.TIPO_CUENTA,
                                    isVisible()
                            ).forNoMoreThan(10).seconds(),

                            SelectFromOptions.byVisibleText("SAVINGS")
                                    .from(PaginaCuentas.TIPO_CUENTA),

                            SelectFromOptions.byValue(cuentaPrincipal)
                                    .from(PaginaCuentas.CUENTA_ORIGEN),

                            Click.on(PaginaCuentas.BOTON_ABRIR_CUENTA),

                            WaitUntil.the(
                                    PaginaCuentas.MENSAJE_CUENTA_ABIERTA,
                                    isVisible()
                            ).forNoMoreThan(10).seconds(),

                            GuardarNuevaCuenta.enMemoria()
                    );
                }
        );
    }

    private AbrirCuentaAhorros() {
    }
}