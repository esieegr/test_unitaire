package esiee.tp_tu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void depositDoitAugmenterLeSolde() {
        BankAccount account = new BankAccount();
        account.deposit(100);
        assertEquals(100, account.getBalance());
    }

    @Test
    void depositInvalideDoitLeverException() {
        BankAccount account = new BankAccount();
        // On essaie de déposer un montant négatif ou nul
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-50);
        });
    }

    @Test
    void withdrawDoitReduireLeSolde() {
        BankAccount account = new BankAccount();
        account.deposit(200);
        account.withdraw(50);
        assertEquals(150, account.getBalance());
    }

    @Test
    void withdrawSuperieurAuSoldeDoitLeverException() {
        BankAccount account = new BankAccount();
        account.deposit(50);
        // On essaie de retirer 100 alors qu'il n'y en a que 50
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(100);
        });
    }
}