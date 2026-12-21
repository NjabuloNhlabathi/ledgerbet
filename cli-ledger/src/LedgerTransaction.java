import java.time.Instant;
import java.util.List;

public record LedgerTransaction(
    String id,
    String description,
    Instant timestamp,
    List<LedgerEntry> entries
) {}
