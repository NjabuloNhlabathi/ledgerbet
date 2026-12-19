public record LedgerEntry(
    String accountId,
    EntryDirection direction,
    long amountCents
) {}
