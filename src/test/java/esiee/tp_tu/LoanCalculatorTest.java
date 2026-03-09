package esiee.tp_tu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoanCalculatorTest {

    @Test
    void calculMensualiteDoitRetournerUneValeurPositive() {
        // Arrange
        LoanCalculator calc = new LoanCalculator();
        // Act
        double resultat = calc.calculMensualite(10000, 0.05, 10);
        // Assert
        assertTrue(resultat > 0);
    }

    @Test
    void capitalNegatifDoitLeverException() {
        LoanCalculator calc = new LoanCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculMensualite(-1000, 0.05, 10);
        });
    }

    @Test
    void tauxNegatifDoitLeverException() {
        LoanCalculator calc = new LoanCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculMensualite(10000, -0.05, 10);
        });
    }

    @Test
    void dureeNulleOuNegativeDoitLeverException() {
        LoanCalculator calc = new LoanCalculator();
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculMensualite(10000, 0.05, 0);
        });
    }
    
    @Test
    void tauxZeroDoitRetournerCapitalDiviseParNombreDeMois() {
        LoanCalculator calc = new LoanCalculator();
        // 1200 euros, 0% d'intérêt, sur 1 an (12 mois) = 100 euros par mois
        double resultat = calc.calculMensualite(1200, 0.0, 1);
        assertEquals(100.0, resultat, 0.001);
    }

    @Test
    void capitalTresFaibleDoitFonctionner() {
        LoanCalculator calc = new LoanCalculator();
        // Test avec un très petit capital (ex: 1 euro sur 1 an)
        double resultat = calc.calculMensualite(1.0, 0.05, 1);
        assertTrue(resultat > 0);
    }

    @Test
    void dureeTresCourteDoitFonctionner() {
        LoanCalculator calc = new LoanCalculator();
        // Test avec la durée minimale (1 an)
        double resultat = calc.calculMensualite(1000, 0.05, 1);
        assertTrue(resultat > 0);
    }
}