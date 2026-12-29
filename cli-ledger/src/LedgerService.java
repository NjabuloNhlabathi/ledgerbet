import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LedgerService {
    private final Map<String, Account> accounts = new HashMap<>();
    private final List<LedgerTransaction> transactions = new ArrayList<>();

    public void createAccount(String id, String name, AccountType type) {
        // TODO: throw IllegalArgumentException if id already exists
           if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Account ID cannot be null or blank");
           }
           if (accounts.containsKey(id)) {
            throw new IllegalArgumentException("Account with ID " + id + " already exists");
           }
         
        // TODO: put new Account into accounts map
         accounts.put(id, new Account(id, name, type));
    }

    public long getBalanceCents(String accountId) {
        // TODO: loop through transactions -> entries
        // TODO: for matching accountId, add if CREDIT, subtract if DEBIT
        return 0;
    }

    public void postTransaction(LedgerTransaction tx) {
        // TODO: 1. check tx.entries() is not null and has >= 2 entries
            if (tx.entries() == null || tx.entries().size() < 2) {
            throw new IllegalArgumentException("Transaction must have at least 2 entries");
            }   
        // TODO: 2. check every entry has amountCents > 0 and accountId exists
        // TODO: 3. check total DEBIT cents == total CREDIT cents
            if (tx.entries() == null || tx.entries().size() < 2) {
            throw new IllegalArgumentException("Transaction must have at least 2 entries");
        }
        // TODO: 4. check no USER_WALLET would drop below 0
               
        // TODO: 5. add tx to transactions
    }

    public long reconcileAll() {
        // TODO: return total CREDIT minus total DEBIT across all saved transactions
        return 0;
    }
}
