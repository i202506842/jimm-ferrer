
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.parabank.models.Cliente;

public class RegistrarClienteParaCuentas {

    public static Performable nuevoCliente() {

        Cliente cliente = new Cliente(
                "Ana",
                "Torres",
                "Av. Peru 123",
                "Lima",
                "Lima",
                "15001",
                "999111222",
                "123-45-6789",
                "",
                "Segura123",
                "Segura123"
        );

        return Task.where("{0} registra un cliente nuevo",

                actor -> actor.attemptsTo(
                        AbrirParaBank.enLaPaginaPrincipal(),
                        IrAlRegistro.desdeLaPaginaPrincipal(),
                        RegistrarCliente.conDatos(cliente),
                        EnviarRegistro.formulario()
                )
        );
    }

    private RegistrarClienteParaCuentas() {
    }
}
