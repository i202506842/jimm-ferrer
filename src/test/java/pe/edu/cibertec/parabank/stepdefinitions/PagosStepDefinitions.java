
package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;

import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElTituloBillPay;
import pe.edu.cibertec.parabank.questions.ElMensajeBillPay;
import pe.edu.cibertec.parabank.questions.ElErrorCuentaDiferente;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PagosStepDefinitions {

    @When("paga un servicio con los siguientes datos:")
    public void pagarServicio(Map<String, String> datos) {

        Beneficiario beneficiario = convertirBeneficiario(datos);

        theActorInTheSpotlight().attemptsTo(
                PagarServicio.con(beneficiario)
        );
    }

    @When("intenta pagar un servicio con cuentas diferentes:")
    public void pagarConCuentasDiferentes(Map<String, String> datos) {

        Beneficiario beneficiario = convertirBeneficiario(datos);

        theActorInTheSpotlight().attemptsTo(
                PagarServicio.con(beneficiario)
        );
    }

    @Then("debería ver el título {string}")
    public void verificarTitulo(String titulo) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTituloBillPay.visible())
                        .isEqualTo(titulo)
        );
    }

    @Then("debería ver la confirmación del pago al beneficiario {string} por {string}")
    public void verificarConfirmacion(String nombre, String monto) {

        Actor actor = theActorInTheSpotlight();

        String cuentaPrincipal = actor.recall(
                ClavesMemoria.CUENTA_PRINCIPAL
        );

        String montoFormateado = new BigDecimal(monto)
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString();

        String mensajeEsperado =
                "Bill Payment to " + nombre
                        + " in the amount of $" + montoFormateado
                        + " from account " + cuentaPrincipal
                        + " was successful.";

        actor.attemptsTo(
                Ensure.that(ElMensajeBillPay.visible())
                        .isEqualTo(mensajeEsperado)
        );
    }

    @Then("debería ver el error de cuentas diferentes")
    public void verificarErrorCuentas() {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElErrorCuentaDiferente.visible())
                        .isEqualTo("The account numbers do not match.")
        );
    }

    private Beneficiario convertirBeneficiario(
            Map<String, String> datos) {

        return new Beneficiario(
                datos.get("nombre"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("cuenta"),
                datos.get("verificarCuenta"),
                datos.get("monto")
        );
    }
}
