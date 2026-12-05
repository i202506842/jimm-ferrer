
package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensajeRegistro;
import pe.edu.cibertec.parabank.questions.ElMensajeValidacion;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.EnviarRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    @When("completa el formulario de registro con estos datos:")
    public void completaElFormulario(Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.conDatos(cliente)
        );
    }

    @When("envía el formulario de registro")
    public void enviaElFormulario() {
        theActorInTheSpotlight().attemptsTo(
                EnviarRegistro.formulario()
        );
    }

    @Then("ve el título de bienvenida del usuario registrado")
    public void veElTituloDeBienvenida() {

        String usuario = theActorInTheSpotlight()
                .recall(ClavesMemoria.USUARIO);

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.deLaPagina())
                        .isEqualTo("Welcome " + usuario)
        );
    }

    @Then("ve el mensaje {string}")
    public void veElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeRegistro.visible())
                        .isEqualTo(mensaje)
        );
    }

    @Then("ve el mensaje de validación {string}")
    public void veElMensajeValidacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeValidacion.visible())
                        .isEqualTo(mensaje)
        );
    }
}
