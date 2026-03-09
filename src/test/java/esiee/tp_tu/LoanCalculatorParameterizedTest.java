package esiee.tp_tu;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class LoanCalculatorParameterizedTest {

    @ParameterizedTest
    @CsvSource({
        "1000, 0.05, 5",
        "5000, 0.03, 10",
        "10000, 0.04, 20"
    })
    void calculMensualiteDoitRetournerUneValeurPositive(double capital, double taux, int duree) {
        LoanCalculator calc = new LoanCalculator();
        assertTrue(calc.calculMensualite(capital, taux, duree) > 0);
    }

    @ParameterizedTest
    @CsvSource({
        "-1000, 0.05, 10",
        "0, 0.05, 10",
        "1000, -0.05, 10",
        "1000, 0.05, 0",
        "1000, 0.05, -5"
    })
    void calculMensualiteAvecValeursInvalidesDoitLeverException(double capital, double taux, int duree) {
        LoanCalculator calc = new LoanCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculMensualite(capital, taux, duree);
        });
    }
}