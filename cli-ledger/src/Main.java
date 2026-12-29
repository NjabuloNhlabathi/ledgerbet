
public class Main {
    public static void main(String[] args) {
        LedgerService ledger = new LedgerService();

        // 1. Create HOUSE, ESCROW, and USER_WALLET accounts


        // 2. Deposit R100 (10_000 cents): DEBIT HOUSE, CREDIT USER_WALLET

        // 3. Place R40 bet (4_000 cents): DEBIT USER_WALLET, CREDIT ESCROW

        // 4. Try invalid R120 overdraft (12_000 cents) inside try/catch

        // 5. Try unbalanced tx (DEBIT 500, CREDIT 400) inside try/catch

        // Print balances and ledger.reconcileAll()
    }
}
