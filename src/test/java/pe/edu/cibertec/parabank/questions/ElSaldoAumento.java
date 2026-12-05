package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElSaldoAumento {

    public static Question<Boolean> en(String aumento) {

        return actor -> {

            String numeroCuenta = actor.recall(
                    ClavesMemoria.NUEVA_CUENTA
            );

            String saldoInicialTexto = actor.recall(
                    ClavesMemoria.SALDO_INICIAL
            );

            actor.attemptsTo(
                    Click.on(PaginaCuentas.ENLACE_RESUMEN_CUENTAS),

                    WaitUntil.the(
                            PaginaCuentas.SALDO_CUENTA.of(numeroCuenta),
                            isVisible()
                    ).forNoMoreThan(10).seconds()
            );

            String saldoActualTexto = ElSaldoCuenta
                    .de(numeroCuenta)
                    .answeredBy(actor);

            BigDecimal saldoInicial = convertirSaldo(saldoInicialTexto);
            BigDecimal saldoActual = convertirSaldo(saldoActualTexto);
            BigDecimal incremento = convertirSaldo(aumento);

            BigDecimal saldoEsperado = saldoInicial.add(incremento);

            return saldoActual.compareTo(saldoEsperado) == 0;
        };
    }

    private static BigDecimal convertirSaldo(String saldo) {

        String valor = saldo
                .replace("$", "")
                .replace(",", "")
                .trim();

        return new BigDecimal(valor);
    }

    private ElSaldoAumento() {
    }
}