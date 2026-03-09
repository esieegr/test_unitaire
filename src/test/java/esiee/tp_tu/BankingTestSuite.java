package esiee.tp_tu;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    LoanCalculatorTest.class,
    LoanCalculatorParameterizedTest.class,
    BankAccountTest.class
})
public class BankingTestSuite {
    // Cette classe reste vide, elle sert de "dossier" pour lancer tous les tests.
}