
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

public class RegistrarCliente {

    public static Performable conDatos(Cliente cliente) {

        String usuario = cliente.usuario().isBlank()
                ? DatosDePrueba.usuarioAleatorio()
                : cliente.usuario();

        Cliente datos = new Cliente(
                cliente.nombre(),
                cliente.apellido(),
                cliente.direccion(),
                cliente.ciudad(),
                cliente.estado(),
                cliente.codigoPostal(),
                cliente.telefono(),
                cliente.ssn(),
                usuario,
                cliente.clave(),
                cliente.confirmacion()
        );

        System.out.println("Usuario generado: " + usuario);

        return Task.where("{0} completa el formulario de registro",
                actor -> {
                    actor.attemptsTo(
                            EscribirSiHayValor.en(PaginaRegistro.NOMBRE, datos.nombre()),
                            EscribirSiHayValor.en(PaginaRegistro.APELLIDO, datos.apellido()),
                            EscribirSiHayValor.en(PaginaRegistro.DIRECCION, datos.direccion()),
                            EscribirSiHayValor.en(PaginaRegistro.CIUDAD, datos.ciudad()),
                            EscribirSiHayValor.en(PaginaRegistro.ESTADO, datos.estado()),
                            EscribirSiHayValor.en(PaginaRegistro.CODIGO_POSTAL, datos.codigoPostal()),
                            EscribirSiHayValor.en(PaginaRegistro.TELEFONO, datos.telefono()),
                            EscribirSiHayValor.en(PaginaRegistro.SSN, datos.ssn()),
                            EscribirSiHayValor.en(PaginaRegistro.USUARIO, datos.usuario()),
                            EscribirSiHayValor.en(PaginaRegistro.CLAVE, datos.clave()),
                            EscribirSiHayValor.en(PaginaRegistro.CONFIRMACION, datos.confirmacion())
                    );

                    actor.remember(ClavesMemoria.USUARIO, usuario);
                }
        );
    }

    private RegistrarCliente() {
    }
}
