package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;

import pe.edu.cibertec.parabank.questions.ElMensajeCuentaAbierta;
import pe.edu.cibertec.parabank.questions.ElMensajeTransferencia;
import pe.edu.cibertec.parabank.questions.ElDetalleTransferencia;
import pe.edu.cibertec.parabank.questions.ElSaldoAumento;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.tasks.*;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CuentasStepDefinitions {

    @Given("que Ana es un cliente registrado en ParaBank")
    public void registrarCliente() {

        OnStage.theActorCalled("Ana").attemptsTo(
                RegistrarClienteParaCuentas.nuevoCliente(),
                GuardarCuentaPrincipal.enMemoria()
        );
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abrirCuenta(String tipo) {

        if (!"SAVINGS".equalsIgnoreCase(tipo)) {
            throw new IllegalArgumentException(
                    "Este escenario requiere una cuenta de tipo SAVINGS."
            );
        }

        theActorInTheSpotlight().attemptsTo(
                AbrirCuentaAhorros.nuevaCuenta()
        );
    }

    @Then("debería ver el mensaje {string}")
    public void verificarMensaje(String mensaje) {

        if (mensaje.equals("Account Opened!")) {

            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElMensajeCuentaAbierta.visible())
                            .contains(mensaje)
            );

        } else if (mensaje.equals("Transfer Complete!")) {

            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElMensajeTransferencia.visible())
                            .contains(mensaje)
            );

        } else {
            throw new IllegalArgumentException(
                    "Mensaje no contemplado: " + mensaje
            );
        }
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transferir(String monto) {

        theActorInTheSpotlight().attemptsTo(
                TransferirFondos.monto(monto)
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void verificarDetalleTransferencia(String monto) {

        Actor actor = theActorInTheSpotlight();

        String cuentaOrigen = actor.recall(
                ClavesMemoria.CUENTA_PRINCIPAL
        );

        String cuentaDestino = actor.recall(
                ClavesMemoria.NUEVA_CUENTA
        );

        String detalleEsperado = monto
                + " has been transferred from account #"
                + cuentaOrigen
                + " to account #"
                + cuentaDestino
                + ".";

        actor.attemptsTo(
                Ensure.that(ElDetalleTransferencia.visible())
                        .isEqualTo(detalleEsperado)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void verificarAumentoSaldo(String aumento) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElSaldoAumento.en(aumento))
                        .isTrue()
        );
    }
}