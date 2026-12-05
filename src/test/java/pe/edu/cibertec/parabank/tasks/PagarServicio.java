
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.userinterfaces.PaginaBillPay;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PagarServicio {

    public static Performable con(Beneficiario beneficiario) {

        return Task.where("{0} realiza el pago de un servicio",

                actor -> {

                    String cuentaPrincipal = actor.recall(
                            ClavesMemoria.CUENTA_PRINCIPAL
                    );

                    actor.attemptsTo(

                            Click.on(PaginaBillPay.ENLACE_BILL_PAY),

                            WaitUntil.the(
                                    PaginaBillPay.NOMBRE,
                                    isVisible()
                            ).forNoMoreThan(10).seconds(),

                            Enter.theValue(beneficiario.nombre())
                                    .into(PaginaBillPay.NOMBRE),

                            Enter.theValue(beneficiario.direccion())
                                    .into(PaginaBillPay.DIRECCION),

                            Enter.theValue(beneficiario.ciudad())
                                    .into(PaginaBillPay.CIUDAD),

                            Enter.theValue(beneficiario.estado())
                                    .into(PaginaBillPay.ESTADO),

                            Enter.theValue(beneficiario.codigoPostal())
                                    .into(PaginaBillPay.CODIGO_POSTAL),

                            Enter.theValue(beneficiario.telefono())
                                    .into(PaginaBillPay.TELEFONO),

                            Enter.theValue(beneficiario.cuenta())
                                    .into(PaginaBillPay.CUENTA),

                            Enter.theValue(beneficiario.verificarCuenta())
                                    .into(PaginaBillPay.VERIFICAR_CUENTA),

                            Enter.theValue(beneficiario.monto())
                                    .into(PaginaBillPay.MONTO),

                            SelectFromOptions.byValue(cuentaPrincipal)
                                    .from(PaginaBillPay.CUENTA_ORIGEN),

                            Click.on(PaginaBillPay.BOTON_ENVIAR)
                    );
                }
        );
    }

    private PagarServicio() {
    }
}
