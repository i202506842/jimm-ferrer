package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;

public class ElSaldoCuenta {

    public static Question<String> de(String numeroCuenta) {
        return actor -> PaginaCuentas.SALDO_CUENTA
                .of(numeroCuenta)
                .resolveFor(actor)
                .getText()
                .trim();
    }

    private ElSaldoCuenta() {
    }
}