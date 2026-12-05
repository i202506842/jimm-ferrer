
package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import io.cucumber.datatable.DataTable;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Cliente;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    @DataTableType
    public Cliente cliente(DataTable tabla) {

        Map<String, String> datos = new HashMap<>();

        for (List<String> fila : tabla.cells()) {

            if (fila.size() != 2) {
                throw new IllegalArgumentException(
                        "Cada fila debe tener dos columnas: campo y valor"
                );
            }

            String campo = Objects.toString(fila.get(0), "").trim();
            String valor = Objects.toString(fila.get(1), "").trim();

            if (!campo.isEmpty()) {
                datos.put(campo, valor);
            }
        }

        return new Cliente(
                datos.get("nombre"),
                datos.get("apellido"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("ssn"),
                datos.get("usuario"),
                datos.get("clave"),
                datos.get("confirmacion")
        );
    }
}
